📘 Dockerize Spring Boot App
🚀 Build Process
Base image: eclipse-temurin:26-jdk (Java 26 JDK from Eclipse Temurin).
Context: dockerizeSpringBootApp project.

🛠 Prerequisites
Install Docker Desktop (docker.com in Bing).
Ensure Java 17+ (or Eclipse Temurin JDK base image) is available.
Have your Spring Boot project ready with a Dockerfile.

📂 Project Structure
dockerizeSpringBootApp/
 ├── src/...
 ├── pom.xml
 ├── Dockerfile
 └── .dockerignore

🐳 Dockerfile Overview
Base image: eclipse-temurin:26-jdk
Copies Spring Boot JAR into container
Exposes port 8081(Host port 8081 → Container port 8080)
So when you access it locally, the correct URL is:
http://localhost:8081/docker/hello

Runs the app with java -jar
Docker build command:
docker build -t dockerize-springboot-app .

Build steps:
Loaded Dockerfile definition.
Pulled metadata for eclipse-temurin:26-jdk.
Applied .dockerignore.
Built application layers successfully.
✅ Result: Image dockerize-springboot-app:latest created.

Today
PS C:\stock-viewer\dockerizeSpringBootApp> docker build -t  dockerize-springboot-App .
[+] Building 0.0s (0/0)                                                                                                        docker:desktop-linux
ERROR: invalid tag "dockerize-springboot-App": repository name must be lowercase
The error is happening because Docker image tags must be lowercase. In your command:

powershell
docker build -t  dockerize-springboot-App .
The tag dockerize-springboot-App contains uppercase letters (A in "App"). Docker doesn’t allow that.

✅ Fix: Use all lowercase for the image name:

powershell
docker build -t dockerize-springboot-app .
or, if you want to include a repository prefix (recommended for consistency):

powershell
docker build -t myrepo/dockerize-springboot-app .
Quick Notes:
Lowercase only: No uppercase letters allowed.

Optional repo prefix: Format is repository/image:tag. If you don’t specify a tag, Docker defaults to :latest.

Example with a tag:

powershell
docker build -t dockerize-springboot-app:1.0 .
That should solve the error instantly.

Do you want me to also show you the best practice naming convention for Docker images (especially for projects you might push to Docker Hub)?

how to stop docker on terminal
2026-07-13T11:21:42.598Z  INFO 1 --- [dockerizeSpringBootApp] [nio-8080-exec-1] o.s.web.servlet.DispatcherServlet        : Initializing Servlet 'dispatcherServlet'
2026-07-13T11:21:42.602Z  INFO 1 --- [dockerizeSpringBootApp] [nio-8080-exec-1] o.s.web.servlet.DispatcherServlet        : Completed initialization in 3 ms
To stop a Docker container that’s running your Spring Boot app, you have a few options depending on how you started it:

1. If you started with docker run
First, list running containers:

bash
docker ps
Find the CONTAINER ID or NAME of your Spring Boot app.

Stop it:

bash
docker stop <container_id_or_name>
2. If you started with docker-compose up
Stop all services with:

bash
docker-compose down
or if you just want to stop without removing containers:

bash
docker-compose stop
3. If you’re inside the container logs (attached mode)
If you ran with:

bash
docker run -it ...
or

bash
docker run ...
and you see logs in your terminal, press:

Ctrl + C → stops the container immediately.

Or detach without stopping: Ctrl + P, Ctrl + Q (this leaves the container running in the background).

💡 Pro tip: If you often need to stop and restart, use docker-compose — it makes managing containers much easier.

Do you want me to show you the exact commands for stopping and restarting your Spring Boot container with a clean workflow (build → run → stop → restart)?

how to delete docker images
To delete Docker images, you can use the docker rmi command. Here are the common ways to do it:

🔹 Step 1: List all images
bash
docker images
This shows all images with their REPOSITORY, TAG, and IMAGE ID.

🔹 Step 2: Delete by image name
bash
docker rmi dockerize-springboot-app
If you tagged it with a version:

bash
docker rmi dockerize-springboot-app:1.0
🔹 Step 3: Delete by image ID
bash
docker rmi <image_id>
(Replace <image_id> with the actual ID from docker images.)

🔹 Step 4: Force delete (if container is using it)
If the image is still in use by a container, you’ll need to stop/remove the container first. Or force delete:

bash
docker rmi -f <image_id>
🔹 Step 5: Remove all unused images
To clean up dangling/unused images:

bash
docker image prune
Or remove all unused images:

bash
docker image prune -a
⚠️ Tip: Always stop and remove containers before deleting their images:

bash
docker ps -a        # list containers
docker stop <id>    # stop container
docker rm <id>      # remove container
Would you like me to show you a one-shot cleanup command that removes all stopped containers and unused images together (a quick way to free space)?


auth.docker.com/desktop/redirect?code=T0Z73hCus3USW-kTH_9k0oDZ1uHLHoN_JtrFJOqGH_btm&state=5_bUPGlup104fYD2DDDcm5j32dJBFIJoPQjvS8Kc6xc
auth.docker.com
please summerize all these for read me file
PS C:\stock-viewer\dockerizeSpringBootApp> docker build -t dockerize-springboot-app .
[+] Building 2.8s (9/9) FINISHED                                                                                               docker:desktop-linux
 => [internal] load build definition from Dockerfile                                                                                           0.0s
 => => transferring dockerfile: 246B                                                                                                           0.0s
 => [internal] load metadata for docker.io/library/eclipse-temurin:26-jdk                                                                      2.4s
 => [auth] library/eclipse-temurin:pull token for registry-1.docker.io                                                                         0.0s
 => [internal] load .dockerignore                                                                                                              0.0s
 => => transferring context: 2B                                                                                                                0.0s
 => [1/3] FROM docker.io/library/eclipse-temurin:26-jdk
Here’s a concise README-style summary of what your Docker build and related context show:

📘 Dockerize Spring Boot App
🚀 Build Process
Base image: eclipse-temurin:26-jdk (Java 26 JDK from Eclipse Temurin).

Context: dockerizeSpringBootApp project.

Docker build command:

bash
docker build -t dockerize-springboot-app .
Build steps:

Loaded Dockerfile definition.

Pulled metadata for eclipse-temurin:26-jdk.

Applied .dockerignore.

Built application layers successfully.

✅ Result: Image dockerize-springboot-app:latest created.

▶️ Running the Container
Start the Spring Boot app:
docker run -p 8081:8080 dockerize-springboot-app

Logs show:
DispatcherServlet initialized.
Application started successfully on port 8080.

Today
PS C:\stock-viewer\dockerizeSpringBootApp> docker build -t  dockerize-springboot-App .
[+] Building 0.0s (0/0)                                                                                                        docker:desktop-linux
ERROR: invalid tag "dockerize-springboot-App": repository name must be lowercase
The error is happening because Docker image tags must be lowercase. In your command:

powershell
docker build -t  dockerize-springboot-App .
The tag dockerize-springboot-App contains uppercase letters (A in "App"). Docker doesn’t allow that.

✅ Fix: Use all lowercase for the image name:

powershell
docker build -t dockerize-springboot-app .
or, if you want to include a repository prefix (recommended for consistency):

powershell
docker build -t myrepo/dockerize-springboot-app .
Quick Notes:
Lowercase only: No uppercase letters allowed.

Optional repo prefix: Format is repository/image:tag. If you don’t specify a tag, Docker defaults to :latest.

Example with a tag:

powershell
docker build -t dockerize-springboot-app:1.0 .
That should solve the error instantly.

Do you want me to also show you the best practice naming convention for Docker images (especially for projects you might push to Docker Hub)?

how to stop docker on terminal
2026-07-13T11:21:42.598Z  INFO 1 --- [dockerizeSpringBootApp] [nio-8080-exec-1] o.s.web.servlet.DispatcherServlet        : Initializing Servlet 'dispatcherServlet'
2026-07-13T11:21:42.602Z  INFO 1 --- [dockerizeSpringBootApp] [nio-8080-exec-1] o.s.web.servlet.DispatcherServlet        : Completed initialization in 3 ms
To stop a Docker container that’s running your Spring Boot app, you have a few options depending on how you started it:

1. If you started with docker run
First, list running containers:

bash
docker ps
Find the CONTAINER ID or NAME of your Spring Boot app.

Stop it:

bash
docker stop <container_id_or_name>
2. If you started with docker-compose up
Stop all services with:

bash
docker-compose down
or if you just want to stop without removing containers:

bash
docker-compose stop
3. If you’re inside the container logs (attached mode)
If you ran with:

bash
docker run -it ...
or

bash
docker run ...
and you see logs in your terminal, press:

Ctrl + C → stops the container immediately.

Or detach without stopping: Ctrl + P, Ctrl + Q (this leaves the container running in the background).

💡 Pro tip: If you often need to stop and restart, use docker-compose — it makes managing containers much easier.

Do you want me to show you the exact commands for stopping and restarting your Spring Boot container with a clean workflow (build → run → stop → restart)?

how to delete docker images
To delete Docker images, you can use the docker rmi command. Here are the common ways to do it:

🔹 Step 1: List all images
bash
docker images
This shows all images with their REPOSITORY, TAG, and IMAGE ID.

🔹 Step 2: Delete by image name
bash
docker rmi dockerize-springboot-app
If you tagged it with a version:

bash
docker rmi dockerize-springboot-app:1.0
🔹 Step 3: Delete by image ID
bash
docker rmi <image_id>
(Replace <image_id> with the actual ID from docker images.)

🔹 Step 4: Force delete (if container is using it)
If the image is still in use by a container, you’ll need to stop/remove the container first. Or force delete:

bash
docker rmi -f <image_id>
🔹 Step 5: Remove all unused images
To clean up dangling/unused images:

bash
docker image prune
Or remove all unused images:

bash
docker image prune -a
⚠️ Tip: Always stop and remove containers before deleting their images:

bash
docker ps -a        # list containers
docker stop <id>    # stop container
docker rm <id>      # remove container
Would you like me to show you a one-shot cleanup command that removes all stopped containers and unused images together (a quick way to free space)?


auth.docker.com/desktop/redirect?code=T0Z73hCus3USW-kTH_9k0oDZ1uHLHoN_JtrFJOqGH_btm&state=5_bUPGlup104fYD2DDDcm5j32dJBFIJoPQjvS8Kc6xc
auth.docker.com
please summerize all these for read me file
PS C:\stock-viewer\dockerizeSpringBootApp> docker build -t dockerize-springboot-app .
[+] Building 2.8s (9/9) FINISHED                                                                                               docker:desktop-linux
 => [internal] load build definition from Dockerfile                                                                                           0.0s
 => => transferring dockerfile: 246B                                                                                                           0.0s
 => [internal] load metadata for docker.io/library/eclipse-temurin:26-jdk                                                                      2.4s
 => [auth] library/eclipse-temurin:pull token for registry-1.docker.io                                                                         0.0s
 => [internal] load .dockerignore                                                                                                              0.0s
 => => transferring context: 2B                                                                                                                0.0s
 => [1/3] FROM docker.io/library/eclipse-temurin:26-jdk
Here’s a concise README-style summary of what your Docker build and related context show:

📘 Dockerize Spring Boot App
🚀 Build Process
Base image: eclipse-temurin:26-jdk (Java 26 JDK from Eclipse Temurin).

Context: dockerizeSpringBootApp project.

Docker build command:

bash
docker build -t dockerize-springboot-app .
Build steps:

Loaded Dockerfile definition.

Pulled metadata for eclipse-temurin:26-jdk.

Applied .dockerignore.

Built application layers successfully.

✅ Result: Image dockerize-springboot-app:latest created.

▶️ Running the Container
Start the Spring Boot app:

bash
docker run -p 8080:8080 dockerize-springboot-app
Logs show:

DispatcherServlet initialized.

Application started successfully on port 8080.

🛑 Stopping the Container
If running attached: press Ctrl + C.
If running detached:
docker ps        # list running containers
docker stop <container_id>

🧹 Cleaning Up
Remove container:
docker rm <container_id>
Remove image:
docker rmi dockerize-springboot-app
Remove unused images:
docker image prune -a

⚡ Best Practices
Always use lowercase names for images.
Tag versions explicitly:
docker build -t dockerize-springboot-app:1.0 .
Use docker-compose for easier lifecycle management.


