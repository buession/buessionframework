/*
 * Licensed to the Apache Software Foundation (ASF) under one or more contributor license agreements.
 * See the NOTICE file distributed with this work for additional information regarding copyright ownership.
 * The ASF licenses this file to you under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is
 * distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and limitations under the License.
 *
 * =========================================================================================================
 *
 * This software consists of voluntary contributions made by many individuals on behalf of the
 * Apache Software Foundation. For more information on the Apache Software Foundation, please see
 * <http://www.apache.org/>.
 *
 * +-------------------------------------------------------------------------------------------------------+
 * | License: http://www.apache.org/licenses/LICENSE-2.0.txt 										       |
 * | Author: Yong.Teng <webmaster@buession.com> 													       |
 * | Copyright @ 2013-2026 Buession.com Inc.														       |
 * +-------------------------------------------------------------------------------------------------------+
 */
package com.buession.json.serializer;

import com.buession.core.utils.ClassUtils;
import com.buession.core.validator.Validate;
import com.buession.json.annotation.Sensitive;
import com.buession.json.strategy.ISensitiveStrategy;
import com.buession.json.strategy.NoneSensitiveStrategy;
import com.buession.lang.Constants;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.BeanProperty;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;
import tools.jackson.databind.annotation.JacksonStdImpl;
import tools.jackson.databind.ser.std.StdScalarSerializer;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author Yong.Teng
 * @since 1.3.1
 */
@JacksonStdImpl
public class SensitiveSerializer extends StdScalarSerializer<CharSequence> {

	private final ISensitiveStrategy strategy;

	private final String format;

	private final String replacement;

	private final static Map<String, ISensitiveStrategy> SENSITIVE_STRATEGY_CACHE = new ConcurrentHashMap<>(8);

	public SensitiveSerializer() {
		this(new NoneSensitiveStrategy(""), "", "***");
	}

	public SensitiveSerializer(ISensitiveStrategy strategy, String format, String replacement) {
		super(CharSequence.class);
		this.strategy = strategy;
		this.format = format;
		this.replacement = replacement;
	}

	@Override
	public void serialize(CharSequence value, JsonGenerator jsonGenerator, SerializationContext context)
			throws JacksonException {
		if(value == null){
			jsonGenerator.writeNull();
		}else if(value.isEmpty()){
			jsonGenerator.writeString(Constants.EMPTY_STRING);
		}else{
			String str;

			if(Validate.hasText(format)){
				str = value.toString()
						.replaceAll(format, Optional.ofNullable(replacement).orElse(Sensitive.DEFAULT_REPLACEMENT));
			}else{
				str = strategy.getFunction().apply(value.toString());
			}

			jsonGenerator.writeString(str);
		}
	}

	@Override
	public ValueSerializer<?> createContextual(SerializationContext context, BeanProperty property) {
		Sensitive annotation = property.getAnnotation(Sensitive.class);

		if(Objects.nonNull(annotation) && CharSequence.class.isAssignableFrom(property.getType().getRawClass())){
			String replacement = annotation.replacement();
			ISensitiveStrategy strategy;

			if(Validate.isEmpty(annotation.format())){
				if(annotation.strategyType() != NoneSensitiveStrategy.class){
					strategy = SENSITIVE_STRATEGY_CACHE.computeIfAbsent(
							annotation.strategyType().getName() + '@' + replacement,
							(key)->ClassUtils.instantiate(annotation.strategyType(), replacement));
				}else{
					strategy = SENSITIVE_STRATEGY_CACHE.computeIfAbsent(
							annotation.strategy().getStrategy().getName() + '@' + replacement,
							(key)->ClassUtils.instantiate(annotation.strategy().getStrategy(), replacement));
				}
			}else{
				strategy = new NoneSensitiveStrategy("");
			}

			return new SensitiveSerializer(strategy, annotation.format(), replacement);
		}

		return this;
	}

}
