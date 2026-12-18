pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/Chiranthr14/replacement-test.git'
            }
        }
        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }
        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }
                stage('SonarQube Analysis') {
            steps {
                withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                    bat 'mvn sonar:sonar -Dsonar.host.url=https://sonarcloud.io -Dsonar.organization=chiranthr14 -Dsonar.projectKey=chiranthr14_replacement-test -Dsonar.token=%SONAR_TOKEN%'
                }
            }
        }                }
            }
        }
    }
}