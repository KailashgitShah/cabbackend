# Use the correct base image
FROM openjdk:8

# Add the JAR file from the target directory to the image
ADD target/cabbackend-0.0.1-SNAPSHOT.jar cabbackend-0.0.1-SNAPSHOT.jar

# Specify the command to run the JAR file
ENTRYPOINT ["java", "-jar", "cabbackend-0.0.1-SNAPSHOT.jar"]
