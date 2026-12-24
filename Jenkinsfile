@Library('company-ci@v1.0.0') _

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

        stage('Java CI') {
            steps {
                javaCI()
            }
        }
    }

    post {
        cleanup {
            deleteDir()
        }
    }
}
