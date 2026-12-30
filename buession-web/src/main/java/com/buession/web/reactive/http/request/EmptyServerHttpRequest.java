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
package com.buession.web.reactive.http.request;

import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpCookie;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.server.RequestPath;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.util.MultiValueMap;
import reactor.core.publisher.Flux;

import java.net.URI;
import java.util.Map;

/**
 * 空 {@link org.springframework.http.server.reactive.ServerHttpRequest} 实现
 *
 * @author Yong.Teng
 * @since 6.0.0
 */
public final class EmptyServerHttpRequest implements ServerHttpRequest {

	@Override
	public String getId() {
		return "";
	}

	@Override
	public RequestPath getPath() {
		return null;
	}

	@Override
	public MultiValueMap<String, String> getQueryParams() {
		return null;
	}

	@Override
	public MultiValueMap<String, HttpCookie> getCookies() {
		return null;
	}

	@Override
	public HttpMethod getMethod() {
		return null;
	}

	@Override
	public URI getURI() {
		return null;
	}

	@Override
	public Map<String, Object> getAttributes() {
		return Map.of();
	}

	@Override
	public Flux<DataBuffer> getBody() {
		return null;
	}

	@Override
	public HttpHeaders getHeaders() {
		return null;
	}

}
