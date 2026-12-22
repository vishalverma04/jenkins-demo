pipeline {
    agent any

    options {
        skipDefaultCheckout()

        timestamps()

        disableConcurrentBuilds()

        timeout(time: 10, unit: 'MINUTES')

        buildDiscarder(
            logRotator(numToKeepStr: '10')
        )
    }

    parameters {
        booleanParam(
            name: 'RUN_TESTS',
            defaultValue: true,
            description: 'Execute unit tests'
        )
    }

    environment {
        APP_NAME = 'jenkins-demo'
        APP_VERSION = "1.0.${BUILD_NUMBER}"
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
                sh 'chmod +x mvnw'
            }
        }

        stage('Environment') {
            steps {
                sh 'java -version'
                sh './mvnw --version'
            }
        }

        stage('Compile') {
            steps {
                sh './mvnw clean compile'
            }
        }

        stage('Test') {
            when {
                expression {
                    return params.RUN_TESTS
                }
            }

            steps {
                sh './mvnw test'
            }
        }

        stage('Package') {
            steps {
                sh './mvnw package -DskipTests'

                echo "Packaged ${env.APP_NAME}"
                echo "Build version: ${env.APP_VERSION}"
            }
        }

        stage('Archive') {
            steps {
                archiveArtifacts(
                    artifacts: 'target/*.jar',
                    fingerprint: true
                )
            }
        }
    }

    post {
        always {
            junit(
                testResults: 'target/surefire-reports/*.xml',
                allowEmptyResults: true
            )
        }

        success {
            echo 'CI Pipeline completed successfully'
        }

        failure {
            echo 'CI Pipeline failed'
        }

        cleanup {
            echo 'Pipeline execution finished'
        }
    }
}