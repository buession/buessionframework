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
package com.buession.json.deserializer.jdk;

import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.annotation.JacksonStdImpl;
import tools.jackson.databind.deser.jdk.JavaUtilCalendarDeserializer;

import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * 将 Unix 时间戳反序列化 {@link java.util.Calendar}
 *
 * @author Yong.Teng
 * @since 6.0.0
 */
@JacksonStdImpl
public final class CalendarUnixTimestampDeserializer extends JavaUtilCalendarDeserializer {

	public CalendarUnixTimestampDeserializer() {
		super();
	}

	public CalendarUnixTimestampDeserializer(Class<? extends Calendar> cc) {
		super(cc);
	}

	public CalendarUnixTimestampDeserializer(JavaUtilCalendarDeserializer src, DateFormat df,
											 String formatString) {
		super(src, df, formatString);
	}

	@Override
	protected CalendarUnixTimestampDeserializer withDateFormat(DateFormat df, String formatString) {
		return new CalendarUnixTimestampDeserializer(this, df, formatString);
	}

	@Override
	protected Date _parseDate(JsonParser parser, DeserializationContext context) throws JacksonException {
		return operatorTime(super._parseDate(parser, context));
	}

	private static Date operatorTime(Date date) {
		if(date != null){
			date.setTime(date.getTime() * 1000L);
		}

		return date;
	}

}
