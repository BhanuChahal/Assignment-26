Eureka + Payment + Order sample solution
---------------------------------------

Projects:
- eureka-server (port 8761)
- payment-service (default port 8082 — run second instance on 8083)
- order-service (port 8081)

Run steps (from project root directories):

1) Build all projects (Maven required):
   mvn -f eureka-server/pom.xml clean package
   mvn -f payment-service/pom.xml clean package
   mvn -f order-service/pom.xml clean package

2) Start Eureka server:
   java -jar eureka-server/target/eureka-server-0.0.1-SNAPSHOT.jar

3) Start two instances of payment-service:
   java -jar -Dserver.port=8082 payment-service/target/payment-service-0.0.1-SNAPSHOT.jar
   java -jar -Dserver.port=8083 payment-service/target/payment-service-0.0.1-SNAPSHOT.jar

   (or change application.yml ports; using -Dserver.port is convenient)

4) Start order-service:
   java -jar order-service/target/order-service-0.0.1-SNAPSHOT.jar

5) Test:
   Visit http://localhost:8761 to see registered services.
   Call: curl http://localhost:8081/orders/1
   Repeat multiple times — paymentStatus / servedByPort should alternate between 8082 and 8083 (round-robin).

Notes:
- This example uses Spring Boot 2.7.x and Spring Cloud 2021.0.x (works with Netflix Eureka client/server).
- If using newer Spring Boot versions, dependency coordinates may need changes.
- For production, use health checks and proper configuration, but this is intentionally minimal for the assessment.
