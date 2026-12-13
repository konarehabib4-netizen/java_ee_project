# Stage 1 : Build du WAR avec Maven et JDK 21
FROM maven:3.9-eclipse-temurin-21 AS builder
WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests -B

# Stage 2 : Runtime WildFly 35 (Jakarta EE 11 + JDK 21)
FROM quay.io/wildfly/wildfly:35.0.1.Final-jdk21

USER root
RUN curl -fsSL -o /tmp/postgresql.jar \
    https://repo1.maven.org/maven2/org/postgresql/postgresql/42.7.5/postgresql-42.7.5.jar \
    && chown jboss:jboss /tmp/postgresql.jar

USER jboss
COPY --chown=jboss:jboss docker/wildfly/configure-datasource.cli /tmp/configure-datasource.cli
RUN /opt/jboss/wildfly/bin/jboss-cli.sh --file=/tmp/configure-datasource.cli \
    && rm -f /tmp/postgresql.jar /tmp/configure-datasource.cli

COPY --from=builder --chown=jboss:jboss /app/target/mini-erp-achats.war \
    /opt/jboss/wildfly/standalone/deployments/mini-erp-achats.war

EXPOSE 8080

CMD ["/opt/jboss/wildfly/bin/standalone.sh", "-b", "0.0.0.0"]
