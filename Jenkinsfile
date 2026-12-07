pipeline {
    agent any

    options {
        skipDefaultCheckout()
    }

    triggers {
        pollSCM('H/5 * * * *')
    }

    parameters {
        string(name: 'NOTIFY_EMAIL', defaultValue: '',
               description: 'Email address for build notifications')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Compile') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/*.xml',
                  allowEmptyResults: true
        }

        success {
            archiveArtifacts artifacts: 'target/*.jar'
            echo 'E-Commerce Build Successful!'
        }

        failure {
            echo 'E-Commerce Build Failed!'
        }

        cleanup {
            script {
                if (params.NOTIFY_EMAIL?.trim()) {
                    mail to: params.NOTIFY_EMAIL,
                         subject: "E-Commerce Build: ${currentBuild.currentResult}",
                         body: "Build details: ${env.BUILD_URL}"
                }
            }
        }
    }
}
