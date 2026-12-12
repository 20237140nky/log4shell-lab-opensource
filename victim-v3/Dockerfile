# ============================================
# 조건 ④ : log4j 2.17.1 + JDK 11 (대조군)
# JNDI lookup 자체가 비활성화 → 근본 차단
# ============================================

FROM maven:3.8-eclipse-temurin-11 AS build
WORKDIR /app
COPY share-adda-api/ .

# 헤더 값을 Log4j로 로깅하는 필터 추가 (JNDI lookup 발화 지점)
COPY RequestHeaderLogger.java src/main/java/com/shareadda/api/ShareAdda/RequestHeaderLogger.java

# log4j 2.14.1 → 2.17.1 로 교체
RUN sed -i '/<artifactId>log4j-core<\/artifactId>/{n;s|2.14.1|2.17.1|}' pom.xml && \
    sed -i '/<artifactId>log4j-api<\/artifactId>/{n;s|2.14.1|2.17.1|}' pom.xml && \
    sed -i '/<artifactId>log4j-slf4j-impl<\/artifactId>/{n;s|2.14.1|2.17.1|}' pom.xml

# spring-boot-maven-plugin의 excludes에 logback 추가
RUN sed -i 's|</excludes>|<exclude><groupId>ch.qos.logback</groupId><artifactId>logback-classic</artifactId></exclude><exclude><groupId>ch.qos.logback</groupId><artifactId>logback-core</artifactId></exclude><exclude><groupId>org.apache.logging.log4j</groupId><artifactId>log4j-to-slf4j</artifactId></exclude></excludes>|' pom.xml

RUN mvn package -DskipTests -B

FROM eclipse-temurin:11-jre-jammy
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8182
ENTRYPOINT ["java", "-jar", "app.jar"]
