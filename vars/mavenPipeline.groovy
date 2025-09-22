def call() {
    pipeline {
        agent any
        tools {
            maven 'MAVEN_HOME'
        }
        stages {
            stage('Checkout') {
                steps {
                    checkout scm
                }
            }

            stage('Build with Maven') {
                steps {
                    echo "Running mvn clean install..."
                    sh "mvn clean install"
                }
            }
        }
    }
}

