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

import tools.jackson.databind.ser.jdk.JavaUtilCalendarSerializer;

import java.text.DateFormat;
import java.util.Calendar;

/**
 * 将 {@link java.util.Calendar} 序列化为 Unix 时间戳
 *
 * @author Yong.Teng
 * @since 6.0.0
 */
public final class CalendarUnixTimestampSerializer extends JavaUtilCalendarSerializer {

	public CalendarUnixTimestampSerializer() {
		super();
	}

	public CalendarUnixTimestampSerializer(Boolean useTimestamp, DateFormat customFormat) {
		super(useTimestamp, customFormat);
	}

	@Override
	public CalendarUnixTimestampSerializer withFormat(Boolean timestamp, DateFormat customFormat) {
		return new CalendarUnixTimestampSerializer(timestamp, customFormat);
	}

	@Override
	protected long _timestamp(Calendar value) {
		return value == null ? 0L : value.getTimeInMillis() / 1000L;
	}

}
