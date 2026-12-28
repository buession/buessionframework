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
package com.buession.redis.client.connection.jedis;

import com.buession.lang.Status;
import com.buession.redis.client.connection.RedisStandaloneConnection;
import com.buession.redis.client.connection.datasource.jedis.JedisDataSource;
import com.buession.redis.core.PoolConfig;
import com.buession.redis.exception.RedisConnectionFailureException;
import redis.clients.jedis.DefaultJedisClientConfig;
import redis.clients.jedis.RedisClient;
import redis.clients.jedis.builders.StandaloneClientBuilder;

import java.io.IOException;
import java.util.Optional;

/**
 * Jedis 单机模式连接器
 *
 * @author Yong.Teng
 */
public class JedisConnection extends AbstractJedisRedisConnection<RedisClient> implements RedisStandaloneConnection {

	/**
	 * 构造函数
	 */
	public JedisConnection() {
		super();
	}

	/**
	 * 构造函数
	 *
	 * @param dataSource
	 * 		Redis 数据源
	 */
	public JedisConnection(JedisDataSource dataSource) {
		super(dataSource);
	}

	/**
	 * 构造函数
	 *
	 * @param dataSource
	 * 		Redis 数据源
	 * @param poolConfig
	 * 		连接池配置
	 *
	 * @since 3.0.0
	 */
	public JedisConnection(JedisDataSource dataSource, PoolConfig poolConfig) {
		super(dataSource, poolConfig);
	}

	@Override
	protected void internalInit() {
		if(client == null){
			final JedisDataSource dataSource = (JedisDataSource) getDataSource();
			final DefaultJedisClientConfig.Builder clientConfigBuilder = DefaultJedisClientConfig.builder();

			commonClientConfigBuilder(clientConfigBuilder);

			if(dataSource.getDatabase() > 0){
				clientConfigBuilder.database(dataSource.getDatabase());
			}

			final StandaloneClientBuilder<RedisClient> builder = RedisClient.builder()
					.hostAndPort(dataSource.getHost(), dataSource.getPort())
					.clientConfig(clientConfigBuilder.build());

			Optional.ofNullable(getConnectionPoolConfig()).ifPresent(builder::poolConfig);
			Optional.ofNullable(getCacheConfig()).ifPresent(builder::cacheConfig);

			client = builder.build();
		}
	}

	@Override
	protected Status doConnect() throws RedisConnectionFailureException {
		if(isConnected()){
			return Status.SUCCESS;
		}

		return client == null ? Status.FAILURE : Status.SUCCESS;
	}

	@Override
	protected void doClose() throws IOException {
	}

}
