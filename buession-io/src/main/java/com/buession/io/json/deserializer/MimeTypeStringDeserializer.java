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
package com.buession.io.json.deserializer;

import com.buession.io.MimeType;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.BeanProperty;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.deser.std.StdScalarDeserializer;

/**
 * 字符串反序列化为 {@link MimeType}
 *
 * @author Yong.Teng
 * @since 2.0.0
 */
public class MimeTypeStringDeserializer extends StdScalarDeserializer<MimeType> {

	public MimeTypeStringDeserializer() {
		super(MimeType.class);
	}

	public MimeTypeStringDeserializer(Class<? extends MimeType> clazz) {
		super(clazz);
	}

	@Override
	public MimeType deserialize(JsonParser jsonParser, DeserializationContext context)
			throws JacksonException {
		Object currentValue = jsonParser.currentValue();
		Class<?> clazz = currentValue.getClass();

		if(clazz.isAssignableFrom(String.class)){
			try{
				return MimeType.parse(currentValue.toString());
			}catch(Exception e){
				return (MimeType) context.handleUnexpectedToken(getValueType(context), jsonParser.currentToken(),
						jsonParser, e.getMessage());
			}
		}

		return (MimeType) context.handleUnexpectedToken(getValueType(context), jsonParser.currentToken(),
				jsonParser, clazz.getName() + " cloud not deserialize to: " + MimeType.class.getName());
	}

	@SuppressWarnings({"unchecked"})
	@Override
	public ValueDeserializer<?> createContextual(DeserializationContext context, BeanProperty property) {
		return new MimeTypeStringDeserializer((Class<MimeType>) property.getType().getRawClass());
	}

}
