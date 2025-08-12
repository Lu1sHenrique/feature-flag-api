# Build
FROM quay.apps.hub.sefa.pa.gov.br/devops/base-images/java/openjdk-17:latest AS builder

## Copia arquivos da aplicação e compila
ADD --chown=$UID:0 . .
RUN mvn clean package -DskipTests -T 2C

# Runtime
FROM quay.apps.hub.sefa.pa.gov.br/devops/base-images/java/openjdk-17-runtime:latest

## Copia artefato da aplicação
RUN mkdir -p /home/default/target
COPY --from=builder /home/default/target/*.jar /home/default/target/application.jar

## Execução da aplicação
EXPOSE 8080
ENTRYPOINT java -jar /home/default/target/application.jar
