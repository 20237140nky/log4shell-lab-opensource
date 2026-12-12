# ============================================
# 조건 ②③ : log4j 2.14.1 + JDK 8u212
# trustURLCodebase=false → 원격 로딩 차단
# (③ 로컬 가젯 체인은 내장 Tomcat 구조상 불확실)
# ============================================

FROM maven:3.8-openjdk-8-slim AS build
WORKDIR /app
COPY share-adda-api/ .

# 헤더 값을 Log4j로 로깅하는 필터 추가 (JNDI lookup 발화 지점)
COPY RequestHeaderLogger.java src/main/java/com/shareadda/api/ShareAdda/RequestHeaderLogger.java

# spring-boot-maven-plugin의 excludes에 logback 추가
RUN sed -i 's|</excludes>|<exclude><groupId>ch.qos.logback</groupId><artifactId>logback-classic</artifactId></exclude><exclude><groupId>ch.qos.logback</groupId><artifactId>logback-core</artifactId></exclude><exclude><groupId>org.apache.logging.log4j</groupId><artifactId>log4j-to-slf4j</artifactId></exclude></excludes>|' pom.xml

RUN mvn package -DskipTests -B

FROM openjdk:8u212-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8182
ENTRYPOINT ["java", \
  "-Dcom.sun.jndi.ldap.object.trustURLCodebase=false", \
  "-jar", "app.jar"]
