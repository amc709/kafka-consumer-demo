# KAFKA CONSUMER WITH SPRINGBOOT

#### Summary
This project is a sample implementation of consuming a Kafka topic message using Spring Boot. The EventService service serves a KafkaListener to any messages published to the topic ("test-topic").  A separate project/repository, springboot-db-kafka, serves as the producer/publisher to the Kafka topic.

#### Tools used
- Docker
- Kafka - I got the latest image from Docker Hub.
- Java 21
- Eclipse


##### Spring Initializer Dependencies
- Spring for Apache Kafka
- Spring Web
- Spring Boot DevTools
- Lombok
