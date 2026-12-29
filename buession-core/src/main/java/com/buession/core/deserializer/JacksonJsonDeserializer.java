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
package com.buession.core.deserializer;

import com.buession.core.type.TypeReference;
import com.buession.core.utils.Assert;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;
import tools.jackson.databind.json.JsonMapper;

import java.lang.reflect.Type;
import java.util.Arrays;

/**
 * Jackson JSON 反序列化
 *
 * @author Yong.Teng
 * @since 2.3.0
 */
public class JacksonJsonDeserializer extends AbstractJsonDeserializer<ObjectMapper> {

	/**
	 * {@link ObjectMapper} 实例
	 */
	private final ObjectMapper objectMapper = JsonMapper.builder()
			.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS)
			.build();

	/**
	 * 构造函数
	 */
	public JacksonJsonDeserializer() {
		configure(objectMapper);
	}

	@Override
	public <V> V deserialize(final String str) throws DeserializerException {
		Assert.isNull(str, "String cloud not be null.");

		try{
			return objectMapper.readValue(str, new tools.jackson.core.type.TypeReference<V>() {

			});
		}catch(JacksonException e){
			throw new DeserializerException(str + " json deserialize to Object failure.", e);
		}
	}

	@Override
	public <V> V deserialize(final String str, final Class<V> clazz) throws DeserializerException {
		Assert.isNull(str, "String cloud not be null.");

		try{
			return objectMapper.readValue(str, clazz);
		}catch(JacksonException e){
			final String className = clazz == null ? "null" : clazz.getName();
			throw new DeserializerException(str + " json deserialize to " + className + " failure.", e);
		}
	}

	@Override
	public <V> V deserialize(final String str, final TypeReference<V> type) throws DeserializerException {
		Assert.isNull(str, "String cloud not be null.");

		try{
			return objectMapper.readValue(str, new tools.jackson.core.type.TypeReference<V>() {

				@Override
				public Type getType() {
					return type.getType();
				}

			});
		}catch(JacksonException e){
			final String typeName = type == null ? "null" : type.getType().getTypeName();
			throw new DeserializerException(str + " json deserialize to " + typeName + " failure.", e);
		}
	}

	@Override
	public <V> V deserialize(final byte[] bytes) throws DeserializerException {
		Assert.isNull(bytes, "Bytes cloud not be null.");

		try{
			return objectMapper.readValue(bytes, new tools.jackson.core.type.TypeReference<>() {

			});
		}catch(JacksonException e){
			throw new DeserializerException(Arrays.toString(bytes) + " json deserialize to Object failure.", e);
		}
	}

	@Override
	public <V> V deserialize(final byte[] bytes, final Class<V> clazz) throws DeserializerException {
		Assert.isNull(bytes, "Bytes cloud not be null.");

		try{
			return objectMapper.readValue(bytes, clazz);
		}catch(JacksonException e){
			final String className = clazz == null ? "null" : clazz.getName();
			throw new DeserializerException(Arrays.toString(bytes) + " json deserialize to " + className + " failure.",
					e);
		}
	}

	@Override
	public <V> V deserialize(final byte[] bytes, final TypeReference<V> type) throws DeserializerException {
		Assert.isNull(bytes, "Bytes cloud not be null.");

		try{
			return objectMapper.readValue(bytes, new tools.jackson.core.type.TypeReference<>() {

				@Override
				public Type getType() {
					return type.getType();
				}

			});
		}catch(JacksonException e){
			final String typeName = type == null ? "null" : type.getType().getTypeName();
			throw new DeserializerException(Arrays.toString(bytes) + " json deserialize to " + typeName + " failure.",
					e);
		}
	}

}
