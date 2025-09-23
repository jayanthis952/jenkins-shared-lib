def call() {                     // 1. Defines a callable function for the shared library
    pipeline {                   // 2. Declarative pipeline block
        agent any                // 3. Runs on any available Jenkins agent
        tools {
            maven 'MAVEN_HOME'   // 4. Uses Maven installation named 'MAVEN_HOME'
        }
        stages {
            stage('Checkout') {  // 5. First stage: checkout code from SCM
                steps {
                    checkout scm
                }
            }

            stage('Build with Maven') { // 6. Second stage: build project
                steps {
                    echo "Running mvn clean install..."
                    sh "mvn clean install"  // runs Maven build on Linux/macOS agent
                }
            }
        }
    }
}
