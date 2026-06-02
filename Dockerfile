FROM eclipse-temurin:17

EXPOSE 8080

ADD target/hibernate-0.0.1-SNAPSHOT.jar jpaRepo.jar

CMD ["java", "-jar", "jpaRepo.jar"]