#FROM ubuntu:latest
#LABEL authors="MSI-PC"
#
#ENTRYPOINT ["top", "-b"]


# ================================
# Stage 1: Build Spring Boot
# ================================


#FROM	            Select a base image
#AS build	        Give the build stage a name
#WORKDIR	        Define the working directory inside the container
#COPY	            Copy files into the image
#RUN	            Execute commands during image building
#EXPOSE	            Document the application's expected port
#ENTRYPOINT	        Define the command executed when the container starts


FROM eclipse-temurin:25-jdk AS build

# Create working directory
WORKDIR /app

# Copy Maven configuration
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./

# Give permission to Maven Wrapper
RUN chmod +x mvnw

# Download dependencies
RUN ./mvnw -B dependency:go-offline

# Copy application source code
COPY src ./src

# Build the application
RUN ./mvnw -B clean package -DskipTests


# ================================
# Stage 2: Run Spring Boot
# ================================

FROM eclipse-temurin:25-jre

# Create working directory
WORKDIR /app

# Copy the generated JAR file
COPY --from=build /app/target/*.jar app.jar

# Document the application port
EXPOSE 8080

# Start Spring Boot
ENTRYPOINT ["java", "-jar", "app.jar"]