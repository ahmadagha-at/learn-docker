FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY . .

RUN chmod +x gradlew
RUN ./gradlew bootJar

EXPOSE 8080

ENTRYPOINT ["sh", "-c", "java -jar build/libs/*.jar"]

#In the previous commit, the Spring Boot JAR had
#to be built manually by running ./gradlew bootJar
#before building the Docker image.

#This version uses a JDK, copies the entire project
#into the image, and runs the Gradle build as part
#of docker build. The JAR is now built automatically
#inside the Docker image and started when the
#container runs.