# ============================================
# 조건 ① : log4j 2.14.1 + JDK 8u181
# trustURLCodebase=true → 원격 클래스 로딩 가능
# ============================================

FROM maven:3.8-openjdk-8-slim AS build
WORKDIR /app
COPY share-adda-api/ .

# 헤더 값을 Log4j로 로깅하는 필터 추가 (JNDI lookup 발화 지점)
COPY RequestHeaderLogger.java src/main/java/com/shareadda/api/ShareAdda/RequestHeaderLogger.java

# spring-boot-maven-plugin의 excludes에 logback 추가
# → fat jar 패키징 시 logback 제외, log4j-slf4j-impl만 남김
RUN sed -i 's|</excludes>|<exclude><groupId>ch.qos.logback</groupId><artifactId>logback-classic</artifactId></exclude><exclude><groupId>ch.qos.logback</groupId><artifactId>logback-core</artifactId></exclude><exclude><groupId>org.apache.logging.log4j</groupId><artifactId>log4j-to-slf4j</artifactId></exclude></excludes>|' pom.xml

RUN mvn package -DskipTests -B

FROM openjdk:8u181-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8182
ENTRYPOINT ["java", \
  "-Dcom.sun.jndi.ldap.object.trustURLCodebase=true", \
  "-jar", "app.jar"]
