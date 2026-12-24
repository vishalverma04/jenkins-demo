@Library('company-ci') _

pipeline {
    agent {
        label 'linux && java21'
    }

    options {
        timestamps()
        disableConcurrentBuilds(abortPrevious: true)
        skipDefaultCheckout()
        timeout(time: 15, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                sh 'chmod +x mvnw'
            }
        }

        stage('Branch Information') {
            steps {
                echo "Node: ${env.NODE_NAME}"
                echo "Branch: ${env.BRANCH_NAME}"
                echo "Commit: ${env.GIT_COMMIT}"
                echo "PR ID: ${env.CHANGE_ID}"
                echo "PR Target: ${env.CHANGE_TARGET}"
            }
        }

        stage('Build and Test') {
            steps {
                buildJava(
                    goals: 'clean verify'
                )
            }
        }
    }

    post {
        cleanup {
            deleteDir()
        }
    }
}
