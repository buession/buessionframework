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
package com.buession.core.serializer;

import com.buession.core.utils.Assert;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

/**
 * Jackson JSON 序列化
 *
 * @author Yong.Teng
 */
public class JacksonJsonSerializer extends AbstractJsonSerializer<ObjectMapper> {

	/**
	 * {@link ObjectMapper} 实例
	 */
	private final ObjectMapper objectMapper = JsonMapper.builder()
			.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS)
			.build();

	/**
	 * 构造函数
	 */
	public JacksonJsonSerializer() {
		configure(objectMapper);
	}

	@Override
	public <V> String serialize(final V object) throws SerializerException {
		Assert.isNull(object, "Object cloud not be null.");

		try{
			return objectMapper.writeValueAsString(object);
		}catch(JacksonException e){
			throw new SerializerException(object.getClass().getName() + " json serialize failure.", e);
		}
	}

	@Override
	public <V> byte[] serializeAsBytes(final V object) throws SerializerException {
		Assert.isNull(object, "Object cloud not be null.");

		try{
			return objectMapper.writeValueAsBytes(object);
		}catch(JacksonException e){
			throw new SerializerException(object.getClass().getName() + " json serialize failure.", e);
		}
	}

}
