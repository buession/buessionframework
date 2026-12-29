# AGENTS.md

Multi-module Java 17 library (`com.buession:*`). Each module is an independent Maven artifact; there is no application entrypoint.

## Build

- There is no root POM and no Maven wrapper. Run Maven from `buession-parent/`; running `mvn` at the repo root fails.
- `buession-parent/` in this repo is only the aggregator. The real build parent is the separate sibling repo `../buession-parent` (`com.buession:parent`). If that version is not in your local Maven repo, install it first:
  ```bash
  (cd ../buession-parent && mvn install -Dmaven.test.skip=true -Dgpg.skip=true)
  ```
- Full build / install:
  ```bash
  cd buession-parent && mvn install -Dmaven.test.skip=true -Dgpg.skip=true
  ```
  `-Dgpg.skip=true` is usually needed locally: the parent binds `maven-gpg-plugin:sign` to `verify`, so `install` otherwise requires a configured signing key.
- Compiler target is 17 (`maven.compiler.target` in the external parent). CI scripts build with `-Dmaven.test.skip=true`.

## Test

- JUnit Jupiter; Surefire runs `**/*Test.java` and `**/*Tests.java`.
- One module: `cd buession-parent && mvn -pl :buession-core -am test`
- One test class (after dependencies are installed): `cd buession-core && mvn -Dtest=StringUtilsTest test`
- Do not assume the full suite is green locally:
  - Redis tests in `buession-redis/src/test` hard-code private-network hosts (`192.168.0.x`) and need Redis Stack modules (JSON, TimeSeries, T-Digest, Top-K).
  - `buession-geoip`'s `DatabaseResolverTest` needs `src/test/resources/maxmind/City.mmdb`, which is not checked in.
  - Many tests print values instead of asserting; a passing suite is not strong verification.
- Checkstyle runs during `validate` for every module using root `checkstyle.xml`. Sources use tabs, and all Java files carry the Apache license header.

## Layout

- Dependency order: `buession-lang` (no dependencies) -> `buession-core` -> `{aop, dao, geoip, git, httpclient, io, jdbc, json, redis, web}`. `httpclient` also uses `io`, `git` uses `json`, and `web` uses `aop`.
- `buession-core`: converters, serializers/deserializers, validators, date/time and type utilities.
- `buession-httpclient`: `ApacheHttpClient` / `JdkHttpClient` / `OkHttpHttpClient` adapters over Apache HC4/HC5, JDK HttpClient and OkHttp. Code under `org/apache/...`, `okhttp3/...` and `jdk/java/net/http/...` adds missing methods/classes; it is intentional compatibility code, not vendored third-party source.
- `buession-redis`: Jedis and Lettuce backends are parallel. Commands are declared in `core/operations/*Operations` and implemented in both `client/jedis` and `client/lettuce`, plus matching `pipeline`, `pubsub` and `transaction` variants. Add a command to all relevant backends.
- `buession-web`: parallel `servlet`, `mvc` and `reactive` (WebFlux) stacks; AOP annotations for cache headers, response headers and real client IP.
- `buession-dao` wraps MyBatis/MongoDB; `buession-jdbc` wraps JDBC pool implementations (Hikari, DBCP2, Druid, Tomcat, UCP) as provided dependencies.
- `buession-io`: `File` wrapper; MIME types come from `src/main/resources/mime.conf` (edit the conf, there is no codegen).
- `buession-geoip`: MaxMind `.mmdb` lookup; `buession-git`: parses `git.properties` from the classpath.

## Conventions

- Version `5.0.2` is repeated in every module POM; keep module and parent versions in lockstep.
- Existing comments/Javadoc are Chinese; match the surrounding `@author` / `@since` style.
- Deprecated APIs are retained for compatibility; do not remove them just to clean warnings without checking `CHANGELOG.md` and the release notes.
- `CHANGELOG.md` is the release log, with Chinese section headings such as 新特性 / 变化 / 优化 / Bug 修复.
- No GitHub Actions workflow runs the Maven test suite: `.travis.yml` is legacy (JDK 8), while current workflows only build the docs site and run security scans. Do not treat CI as test verification.
