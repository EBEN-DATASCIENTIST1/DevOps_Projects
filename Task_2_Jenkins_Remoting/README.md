# Jenkins Remoting — Remote Linux Agent

## 1. Project Overview

This project demonstrates Jenkins Remoting by connecting a separate Linux agent container to a Jenkins controller and executing a Pipeline job on that agent.

The controller and agent run as separate Docker containers on the same Windows computer through Docker Desktop and WSL2. The agent connects to Jenkins using an inbound-agent WebSocket connection.

## 2. Objectives

- Set up a Jenkins controller and a remote Linux agent.
- Connect the agent to the controller using Jenkins Remoting.
- Execute build jobs remotely on the agent rather than on the controller.
- Verify the agent's operating system, Java installation, Git installation, and workspace.
- Demonstrate node separation and container-level isolation.

## 3. Architecture

```text
Windows Host
│
└── Docker Desktop / WSL2
    │
    └── Docker Bridge Network: jenkins-network
        │
        ├── Jenkins Controller
        │   ├── Image: jenkins/jenkins:lts-jdk21
        │   ├── Container: jenkins-controller
        │   └── Host Access: http://localhost:8081
        │
        └── Linux Inbound Agent
            ├── Image: Built from ./agent/Dockerfile
            ├── Container: linux-agent-01
            ├── Node Name: linux-agent-01
            ├── Labels: linux, docker, remote
            └── Connection: WebSocket / Jenkins Remoting
```

The Jenkins controller uses a persistent Docker named volume for `/var/jenkins_home`.

The Linux agent uses `/home/jenkins/agent` as its working directory.

## 4. Project Structure

```text
Task_2_Jenkins_Remoting/
│
├── agent/
│   └── Dockerfile
│
├── screenshots/
│
├── .env
├── .gitignore
├── docker-compose.yml
└── README.md
```

The `.env` file stores the Jenkins agent authentication secret and must not be committed to source control.

## 5. Prerequisites

- Windows 11.
- Docker Desktop with Linux container support.
- Windows Subsystem for Linux (WSL2).
- Docker Compose.
- Internet connection for downloading Docker images.
- Jenkins administrator access.

## 6. Configuration and Implementation

### 6.1 Jenkins Controller

The Jenkins controller was deployed using the official Docker image:

```text
jenkins/jenkins:lts-jdk21
```

The controller container is named:

```text
jenkins-controller
```

Jenkins is accessible through:

```text
http://localhost:8081
```

Port 8081 was selected because port 8080 was already occupied by another local service.

Jenkins data is persisted using a Docker named volume.

### 6.2 Linux Agent Dockerfile

A custom Linux agent image was created using the official Jenkins inbound-agent image.

**Dockerfile:**

```dockerfile
FROM jenkins/inbound-agent:jdk21

USER root

RUN apt-get update && apt-get install -y --no-install-recommends \
    git curl bash && rm -rf /var/lib/apt/lists/*

USER jenkins
```

This image provides Java through the base image and installs Git, curl, and Bash.

### 6.3 Jenkins Agent Configuration

A permanent Jenkins node was created with the following configuration:

| Configuration         | Value                                        |
| --------------------- | -------------------------------------------- |
| Node name             | linux-agent-01                               |
| Node type             | Permanent Agent                              |
| Remote root directory | /home/jenkins/agent                          |
| Labels                | linux docker remote                          |
| Launch method         | Launch agent by connecting to the controller |
| Connection protocol   | WebSocket                                    |

The agent uses an inbound connection to communicate with the Jenkins controller.

### 6.4 Agent Authentication

The agent secret was obtained from the Jenkins node configuration.

Only the secret token following the `-secret` argument was stored in the local `.env` file.

```text
JENKINS_SECRET=YOUR_SECRET_TOKEN
```

The actual secret must remain private and must not be included in this documentation or committed to source control.

The `.gitignore` file excludes `.env` from Git tracking.

## 7. Running the Project

Run the following commands in PowerShell from the project root directory.

### Step 1: Start Jenkins Controller

```powershell
docker compose up -d jenkins
```

Wait for Jenkins to become available at:

```text
http://localhost:8081
```

Confirm that the controller is running.

### Step 2: Build and Start the Linux Agent

After creating the Jenkins node and placing its secret token in `.env`, run:

```powershell
docker compose up -d --build linux-agent
```

If the agent image has already been built, use:

```powershell
docker compose up -d --no-build linux-agent
```

### Step 3: Verify Running Containers

```powershell
docker ps
```

Both `jenkins-controller` and `linux-agent-01` should be running.

### Step 4: Check Agent Logs

```powershell
docker logs --tail 40 linux-agent-01
```

A successful connection produces messages similar to:

```text
INFO: WebSocket connection open
INFO: Connected
```

### Step 5: Verify Jenkins Node

Open Jenkins:

```text
http://localhost:8081
```

Navigate to:

**Manage Jenkins → Nodes**

Verify that both the controller and `linux-agent-01` are online.

## 8. Remote Pipeline Execution

A Jenkins Pipeline job named:

```text
Remote-Linux-Agent-Test
```

was created to test remote execution.

The following Pipeline script was used:

```groovy
pipeline {
    agent {
        label 'linux-agent-01'
    }

    stages {
        stage('Agent Information') {
            steps {
                sh '''
                    echo "===== JENKINS REMOTE EXECUTION ====="

                    echo "Hostname:"
                    hostname

                    echo "Operating System:"
                    uname -a

                    echo "Java Version:"
                    java -version

                    echo "Git Version:"
                    git --version

                    echo "Workspace:"
                    pwd
                '''
            }
        }
    }
}
```

The Pipeline was saved and executed using **Build Now**.

The build was inspected through **Console Output**.

## 9. Test Results

The successful demonstration was completed in **Build #3**.

The Jenkins console output confirmed:

```text
Running on linux-agent-01
```

The agent successfully executed the Pipeline commands.

### 9.1 Environment Verification

| Check              | Observed Result                                         |
| ------------------ | ------------------------------------------------------- |
| Hostname           | `3cdd5e0a3284`                                          |
| Operating System   | Linux x86_64 / GNU/Linux                                |
| Kernel Environment | Microsoft WSL2                                          |
| Java Version       | OpenJDK 21.0.13.1 LTS                                   |
| Git Version        | 2.47.3                                                  |
| Workspace          | `/home/jenkins/agent/workspace/Remote-Linux-Agent-Test` |
| Build Number       | #3                                                      |
| Build Result       | SUCCESS                                                 |

### 9.2 Final Build Output

```text
[Pipeline] End of Pipeline

Finished: SUCCESS
```

This confirms that Jenkins successfully scheduled and executed the Pipeline on the remote Linux agent.

## 10. Security and Isolation

The project implements the following security measures:

- The Jenkins controller and Linux agent run in separate Docker containers.
- The agent connects through an inbound WebSocket connection.
- Agent authentication uses a Jenkins-generated secret.
- The secret is stored in a local `.env` file.
- The `.env` file is excluded from Git using `.gitignore`.
- The agent runs as the `jenkins` user after image setup.
- Container separation provides process and filesystem isolation.

Container isolation is useful for separating workloads, but it is not equivalent to a separate physical machine or a complete security boundary for untrusted workloads.

Do not publish the agent secret, Jenkins credentials, or unredacted configuration output.

## 11. Scope and Limitations

This implementation uses one physical Windows computer.

Docker Desktop and WSL2 provide the Linux environment in which the Jenkins controller and Linux agent run as separate containers.

The project demonstrates:

- Jenkins Remoting.
- Remote-node scheduling.
- Remote Pipeline execution.
- Separate container environments.
- Agent authentication using a secret.
- WebSocket communication.

However, it does not demonstrate execution across separate physical computers or different CPU architectures.

Both nodes report Linux `amd64` / `x86_64`.

To demonstrate cross-machine or cross-architecture execution, additional physical or virtual machines with appropriately configured agents would be required.

## 12. Project Evidence

The `screenshots/` directory contains evidence of the implementation and successful execution:

1. Jenkins Nodes page showing the controller and `linux-agent-01` online.
2. Docker containers showing the Jenkins controller and Linux agent running.
3. Jenkins Pipeline job showing successful Build #3.
4. Console Output showing `Running on linux-agent-01` and `Finished: SUCCESS`.

## 13. Conclusion

The Jenkins Remoting project was successfully implemented and tested.

A Jenkins controller was deployed alongside a separate Linux inbound agent container. The agent connected to the controller using WebSocket communication and successfully executed a Jenkins Pipeline remotely.

The successful build verified the Linux environment, Java installation, Git installation, and agent workspace.

This project demonstrates the fundamental concepts of Jenkins distributed build execution, remote agents, container isolation, and CI/CD automation.
