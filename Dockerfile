# Étape de construction: Utilisation d'une image Maven avec JDK intégré pour construire l'application
FROM maven:3.8.4-openjdk-17-slim AS build
COPY src /home/app/src
COPY pom.xml /home/app
RUN mvn -f /home/app/pom.xml clean package -DskipTests

# Étape de déploiement: Utilisation d'une image Java pour exécuter l'application
FROM openjdk:17-slim
COPY --from=build /home/app/target/*.jar /usr/local/lib/calendarevent.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "/usr/local/lib/calendarevent.jar"]
