# Jenkins CI/CD Pipeline – Deploy Website on AWS EC2 using Nginx

## Project Overview

This project demonstrates how to deploy a static website automatically using a Jenkins CI/CD Pipeline on an AWS EC2 instance.

The website source code is stored in a GitHub repository. Jenkins pulls the latest code from GitHub, executes a testing stage, and deploys the `index.html` file into the Nginx web server directory.

The deployed website is accessible through the public IP address of the EC2 instance.

## Technologies Used

- **AWS EC2** – Cloud server for hosting Jenkins and Nginx.
- **Git & GitHub** – Source code management.
- **Jenkins** – CI/CD automation.
- **Groovy** – Jenkins Pipeline scripting.
- **Nginx** – Web server for hosting the website.
- **Linux (Ubuntu)** – Server operating system.

## Project Architecture

```text
        Developer
            |
            | Push Website Code
            v
       GitHub Repository
            |
            | Pull Source Code
            v
       Jenkins Pipeline
            |
            v
       +------------+
       | Pull Stage |
       +------------+
            |
            v
       +------------+
       | Test Stage |
       +------------+
            |
            v
       +--------------+
       | Deploy Stage |
       +--------------+
            |
            | Copy index.html
            v
       /var/www/html/
            |
            v
        Nginx Server
            |
            v
      EC2 Public IP
            |
            v
       Live Website
```

## AWS EC2 Configuration

An AWS EC2 instance was launched with Ubuntu to configure Jenkins and Nginx.

### Installed Software

- Java (required for Jenkins)
- Jenkins
- Git
- Nginx

### Nginx Installation

Nginx was installed on the EC2 instance using the following commands:

```bash
sudo apt update
sudo apt install nginx -y
sudo systemctl start nginx
sudo systemctl enable nginx
```

To check the Nginx service:

```bash
sudo systemctl status nginx
```

## GitHub Repository

The website source code is maintained in GitHub.

**Repository:** https://github.com/Shubham-Dahake/testtt

Jenkins connects to the GitHub repository and pulls the source code from the `main` branch.

## Jenkins Pipeline Configuration

A Jenkins Pipeline was created using Pipeline Syntax with a Groovy script.

### Jenkinsfile

```groovy
pipeline {
    agent any

    stages {
        stage('Pull') {
            steps {
                git branch: 'main', url: 'https://github.com/Shubham-Dahake/testtt'
            }
        }

        stage('Test') {
            steps {
                echo 'Testing..'
            }
        }

        stage('Deploy') {
            steps {
                sh '''
                    cp /var/lib/jenkins/workspace/testing/index.html /var/www/html/
                '''
            }
        }
    }
}
```

## Pipeline Stages Explained

### 1. Pull Stage

- Connects Jenkins to the GitHub repository.
- Pulls the latest source code from the `main` branch.
- Stores the downloaded files in the Jenkins workspace.

### 2. Test Stage

- Executes the testing stage.
- Displays the message `Testing..` in the Jenkins console output.

### 3. Deploy Stage

- Copies the `index.html` file from the Jenkins workspace.
- Places the file inside the Nginx web root directory.
- Makes the website available through the EC2 public IP.

Deployment command:

```bash
cp /var/lib/jenkins/workspace/testing/index.html /var/www/html/
```

**Note:** The Jenkins user was given the required directory ownership permissions to copy files into `/var/www/html/`.

```bash
sudo chown -R jenkins:jenkins /var/www/html/
```

## Deployment Process

1. Upload the website source code to GitHub.
2. Configure a Jenkins Pipeline job.
3. Connect Jenkins with the GitHub repository.
4. Execute the Pull stage to download the source code.
5. Execute the Test stage.
6. Execute the Deploy stage to copy the website file.
7. Nginx serves the deployed website.

## Access the Deployed Website

After successful pipeline execution, access the website using:

```text
http://YOUR_EC2_PUBLIC_IP
```

Make sure the EC2 Security Group allows inbound HTTP traffic on port `80`.

## Project Outcome

- Successfully configured Jenkins on AWS EC2.
- Integrated Jenkins with GitHub.
- Created a CI/CD Pipeline using Groovy.
- Automated website deployment through Jenkins.
- Hosted a static website using Nginx.
- Accessed the deployed website through the EC2 public IP address.

## Key Learnings

- Jenkins installation and configuration.
- GitHub integration with Jenkins.
- Writing Jenkins Pipeline scripts using Groovy.
- Understanding CI/CD pipeline stages.
- Linux file permissions and ownership using `chown`.
- Nginx web server configuration.
- Deploying websites on AWS EC2.

---

**Project:** Automated Website Deployment using Jenkins CI/CD Pipeline on AWS EC2

**Author:** Shubham Dahake
