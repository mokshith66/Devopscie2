
pipeline {
    agent any

    tools {
        jdk 'JDK 25'
        maven 'Maven-3.10'
    }

    stages {

        stage('SCM Synchronization') {
            steps {
                echo 'Fetching source code from GitHub'
                checkout scm
            }
        }

        stage('Static Verification') {
            steps {
                echo 'Validating Maven project'
                bat 'mvn -f Devopscie2/pom.xml validate'
            }
        }

        stage('Compilation & Automated Testing') {
            steps {
                echo 'Compiling and executing JUnit tests'

                bat 'mvn -f Devopscie2/pom.xml clean package'
            }

            post {
                always {
                    junit 'Devopscie2/target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Starting SonarQube analysis'

                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn -f Devopscie2/pom.xml sonar:sonar -Dsonar.projectKey=Devopscie2'
                }
            }
        }
    }

    post {
        success {
            echo 'Pipeline completed successfully!'
            echo 'Build, tests and SonarQube analysis passed.'
        }

        failure {
            echo 'Pipeline failed. Check Console Output.'
        }

        always {
            echo 'Pipeline execution completed.'
        }
    }
}
