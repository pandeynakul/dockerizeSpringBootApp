🛠 Prerequisites
Install Docker Desktop (docker.com ).
Ensure Java 17+ (or Eclipse Temurin JDK base image) is available.
Have your Spring Boot project ready with a Dockerfile.

📘 Dockerize Spring Boot App
🚀 Build Process
Base image: eclipse-temurin:26-jdk (Java 26 JDK from Eclipse Temurin).
Context: dockerizeSpringBootApp project.
Docker build command:
# docker build -t dockerize-springboot-app .
# docker images
# docker run -p 8081:8080 dockerize-springboot-app

🐳 Dockerfile Overview
Base image: eclipse-temurin:26-jdk
Copies Spring Boot JAR into container
Exposes port 8080


Build steps:
Loaded Dockerfile definition.
Pulled metadata for eclipse-temurin:26-jdk.
Applied .dockerignore.
Built application layers successfully.
✅ Result: Image dockerize-springboot-app:latest created.

▶️ Running the Container
Start the Spring Boot app:
# docker run -p 8081:8080 dockerize-springboot-app

🧹 Cleaning Up
Remove container:
# docker rm <container_id>
Remove image:
# docker rmi dockerize-springboot-app
Remove unused images:
# docker image prune -a

⚠️ Tip: Always stop and remove containers before deleting their images:
docker ps -a        # list containers
docker stop <id>    # stop container
docker rm <id>      # remove container

So when you access it locally, the correct URL is:
http://localhost:8081/docker/hello

⚡ Best Practices
Use lowercase names for images.
Tag versions explicitly (:1.0, :latest).


