# CodeAlpha DevOps Internship — Task 4

## Web Server Using Docker

### 1. Project Overview

This project demonstrates how to containerize and deploy a custom web server using Docker.

An Nginx web server is packaged into a custom Docker image, which serves a personalized HTML webpage. The application runs inside a Docker container and is accessible through a web browser.

### 2. Technologies Used

- Docker
- Docker Desktop
- Nginx
- HTML5
- Windows PowerShell
- WSL 2

### 3. Project Structure

```text
Task_4_Docker_Web_Server/
│
├── Dockerfile
├── index.html
├── README.md
└── screenshots/
```

### 4. Dockerfile Explanation

The Dockerfile defines how the custom Docker image is built.

```dockerfile
FROM nginx:latest

COPY index.html /usr/share/nginx/html/index.html

EXPOSE 80
```

- `FROM nginx:latest`: Uses the official Nginx image as the base image.
- `COPY`: Copies the custom webpage into Nginx's default web directory.
- `EXPOSE 80`: Documents the port used by the Nginx web server inside the container.

### 5. Build the Docker Image

Run the following command from the project directory:

```powershell
docker build -t codealpha-web:v1 .
```

### 6. Run the Docker Container

```powershell
docker run -d -p 8080:80 --name codealpha-web --restart unless-stopped codealpha-web:v1
```

Port mapping:

- Host port: `8080`
- Container port: `80`

The application is accessible at:

http://localhost:8080

### 7. Verification and Monitoring

Check the running container:

```powershell
docker ps
```

Check container logs:

```powershell
docker logs codealpha-web
```

Monitor container resource usage:

```powershell
docker stats --no-stream codealpha-web
```

Verify the HTTP response:

```powershell
Invoke-WebRequest http://localhost:8080 -UseBasicParsing
```

Expected result:

```text
StatusCode        : 200
StatusDescription : OK
```

### 8. Restart Policy

The container uses the `unless-stopped` restart policy.

This allows Docker to restart the container automatically after a Docker daemon restart, unless the container was explicitly stopped.

### 9. Key Learning Outcomes

- Understanding Docker images and containers.
- Writing a Dockerfile.
- Building a custom Docker image.
- Deploying an Nginx web server inside a container.
- Configuring host-to-container port mapping.
- Inspecting container logs and resource usage.
- Configuring Docker restart policies.
- Verifying a deployed web application through HTTP.

### 10. Screenshots

The `screenshots/` directory contains evidence of the Docker image, running container, deployed webpage, logs, and HTTP verification.

---

**Project:** Web Server Using Docker  
**Internship:** CodeAlpha DevOps Internship
