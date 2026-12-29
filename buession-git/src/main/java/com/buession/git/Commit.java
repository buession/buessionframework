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
package com.buession.git;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.ZonedDateTime;
import java.util.Optional;

/**
 * Commit
 *
 * @param time
 * 		--
 * @param id
 * 		--
 * @param author
 * 		--
 * @param committer
 * 		--
 * @param user
 * 		--
 * @param message
 * 		--
 *
 * @author Yong.Teng
 * @since 2.2.0
 */
public record Commit(ZonedDateTime time, Id id, Author author, Committer committer, User user, Message message)
		implements Info {

	public ZonedDateTime getTime() {
		return time();
	}

	public Id getId() {
		return id();
	}

	public Author getAuthor() {
		return author();
	}

	public Committer getCommitter() {
		return committer();
	}

	/**
	 * 返回 Commit 用户
	 *
	 * @return Commit 用户
	 */
	public User getUser() {
		return user();
	}

	/**
	 * 返回 Commit 信息
	 *
	 * @return Commit 信息
	 */
	public Message getMessage() {
		return message();
	}

	@Override
	public String toString() {
		final GitInfoBuilder builder = GitInfoBuilder.getInstance("commit")
				.append("time", time())
				.append("id", Optional.ofNullable(id()).orElseGet(()->new Id(null, null, null, null)))
				.append("author", Optional.ofNullable(author()).orElseGet(()->new Author(null)))
				.append("committer", Optional.ofNullable(committer()).orElseGet(()->new Committer(null)))
				.append("user", Optional.ofNullable(user()).orElseGet(()->new User(null, null)))
				.append("message", Optional.ofNullable(message()).orElseGet(()->new Message(null, null)));

		return builder.build();
	}

	public record Id(String value, String abbrev, String describe, String describeShort) implements Info {

		public String getValue() {
			return value();
		}

		public String getAbbrev() {
			return abbrev();
		}

		public String getDescribe() {
			return describe();
		}

		public String getDescribeShort() {
			return describeShort();
		}

		@Override
		public String toString() {
			final GitInfoBuilder builder = GitInfoBuilder.getInstance("commit.id")
					.append(null, value())
					.append("abbrev", abbrev())
					.append("describe", describe())
					.append("describe-short", describeShort());

			return builder.build();
		}

	}

	public record User(String name, String email) implements Info {

		/**
		 * 返回用户名称
		 *
		 * @return 用户名称
		 */
		public String getName() {
			return name();
		}

		/**
		 * 返回用户 E-mail
		 *
		 * @return 用户 E-mail
		 */
		public String getEmail() {
			return email();
		}

		@Override
		public String toString() {
			final GitInfoBuilder builder = GitInfoBuilder.getInstance("commit.user")
					.append("name", name())
					.append("email", email());

			return builder.build();
		}

	}

	public record Author(ZonedDateTime time) implements Info {

		/**
		 * 返回时间
		 *
		 * @return 时间
		 */
		public ZonedDateTime getTime() {
			return time();
		}

		@Override
		public String toString() {
			final GitInfoBuilder builder = GitInfoBuilder.getInstance("commit.author")
					.append("time", time());

			return builder.build();
		}

	}

	public record Committer(ZonedDateTime time) implements Info {

		/**
		 * 返回时间
		 *
		 * @return 时间
		 */
		public ZonedDateTime getTime() {
			return time();
		}

		@Override
		public String toString() {
			final GitInfoBuilder builder = GitInfoBuilder.getInstance("commit.committer")
					.append("time", time());

			return builder.build();
		}

	}

	/**
	 * Commit 信息
	 *
	 * @param full
	 * 		-
	 * @param $short
	 * 		-
	 */
	public record Message(String full, @JsonProperty(value = "short") String $short) implements Info {

		public String getFull() {
			return full();
		}

		public String getShort() {
			return $short();
		}

		@Override
		public String toString() {
			final GitInfoBuilder builder = GitInfoBuilder.getInstance("commit.message")
					.append("full", full())
					.append("short", $short());

			return builder.build();
		}

	}

}
