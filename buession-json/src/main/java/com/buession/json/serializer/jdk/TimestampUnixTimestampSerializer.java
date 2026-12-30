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
package com.buession.json.serializer.jdk;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.annotation.JacksonStdImpl;
import tools.jackson.databind.ser.jdk.DateTimeSerializerBase;

import java.text.DateFormat;

/**
 * 将 Unix 时间戳反序列化 {@link java.sql.Timestamp}
 *
 * @author Yong.Teng
 * @since 6.0.0
 */
@JacksonStdImpl
public final class TimestampUnixTimestampSerializer extends DateTimeSerializerBase<java.sql.Timestamp> {

	public TimestampUnixTimestampSerializer() {
		this(null, null);
	}

	public TimestampUnixTimestampSerializer(Boolean useTimestamp, DateFormat customFormat) {
		super(java.sql.Timestamp.class, useTimestamp, customFormat);
	}

	@Override
	public TimestampUnixTimestampSerializer withFormat(Boolean timestamp, DateFormat customFormat) {
		return new TimestampUnixTimestampSerializer(timestamp, customFormat);
	}

	@Override
	public void serialize(java.sql.Timestamp value, JsonGenerator generator, SerializationContext provider)
			throws JacksonException {
		if(_asTimestamp(provider)){
			generator.writeNumber(_timestamp(value));
		}else{
			_serializeAsString(value, generator, provider);
		}
	}

	@Override
	protected long _timestamp(java.sql.Timestamp value) {
		return value == null ? 0L : value.getTime() / 1000L;
	}

}
