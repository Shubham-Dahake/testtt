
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
                    sudo apt install nginx -y
                    sudo systemctl start nginx
                    sudo systemctl enable nginx
                    sudo cp /var/lib/jenkins/workspace/testing/index.html /var/www/html/
                '''
            }
        }
    }
}
