FROM maven:3.6.0-jdk-11 as maven
WORKDIR /app
COPY ./pom.xml /app
COPY ./src /app/src
RUN mvn -f /app/pom.xml clean install -DskipTests=true -Dhttps.protocols=TLSv1.2 

FROM gcr.io/distroless/java:11
WORKDIR /app
COPY --from=maven /app/target/CarbonXApplication.jar /app/CarbonXApplication.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/CarbonXApplication.jar"]

