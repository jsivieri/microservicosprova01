Projeto de exemplo com 3 microserviços Spring Boot (em memória):

Módulos:
- user-api (porta 8080)
- product-api (porta 8081)
- shopping-api (porta 8082)

Pré-requisitos:
- Java 17
- Maven

Build e execução:
1) Build do projeto pai:
   mvn -T1C -DskipTests package

2) Rodar serviços (cada um em um terminal):
   cd user-api
   mvn spring-boot:run

   cd product-api
   mvn spring-boot:run

   cd shopping-api
   mvn spring-boot:run

Ou usar os jars em `user-api/target`, `product-api/target`, `shopping-api/target`.

Depois de iniciados, execute as coleções Postman (as coleções estão na pasta `provapratica`).
