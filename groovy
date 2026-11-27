pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                // Change 'main' to 'master' if your GitHub repo uses master as the default branch
                git branch: 'main', url: 'https://github.com/sudeepthamaryala/SportManagementSystem.git'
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

        stage('Package') {
            steps {
                bat 'mvn package'
            }
        }
    }

    post {
        success {
            echo 'Build and packaging completed successfully!'
        }
        failure {
            echo 'Pipeline failed. Check the Console Output for errors.'
        }
    }
}
