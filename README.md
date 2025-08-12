# feature-flag-api

Insira uma descrição para o projeto.

## Funcionalidades

- Insira uma lista resumida de funcionalidades do projeto.

## Tecnologias

- O microsserviço foi desenvolvido utilizando [Spring Boot 3](https://spring.io/projects/spring-boot)
  com [Java 17](https://www.oracle.com/java/technologies/downloads/#java17).
- Para controle de dependências e build foi utilizado [Maven](https://maven.apache.org/).
- Para documentação da API foi utilizado [Swagger](https://swagger.io/).
- Para execução do microsserviço em um container foi utilizado [Docker](https://www.docker.com/).
- Para gestão das configurações do microsserviço foi
  utilizado [Spring Cloud Config](https://spring.io/projects/spring-cloud-config), conectado ao Config Server do
  ambiente SEFA _(ver
  repositórios [config-server](https://gitlab.sefa.pa.gov.br/sefa/configuracao-aplicacoes/config-server)
  e [config-server-data](https://gitlab.sefa.pa.gov.br/sefa/configuracao-aplicacoes/config-server-data))_.

## Requisitos

Esse microsserviço pode ser rodado localmente com Spring Boot ou utilizando um container Docker.

### Executar com Spring Boot

É necessário ter o [Java 17](https://www.oracle.com/java/technologies/downloads/#java17) e
o [Maven](https://maven.apache.org/) instalados em sua máquina.

Utilize sua IDE de preferência para executar o projeto ou execute o comando abaixo no diretório raíz do projeto:

```shell
mvn spring-boot:run
```

### Executar com Docker

Certifique-se de ter o [Docker](https://www.docker.com/get-docker) instalado em sua máquina.

Execute o projeto utilizando Docker Compose.

```shell
docker-compose up -d
```
