pipeline {
    agent any

    environment {
        APP_NAME = 'shopcalc-143'
        IMAGE    = "shopcalc-143:${BUILD_NUMBER}"
        REG_NO   = 'SP23-BSE-143'
        APP_PORT = '8143'
    }

    options {
        skipDefaultCheckout()
        timeout(time: 20, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    triggers {
        pollSCM('H/2 * * * *')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build') {
            steps {
                sh 'mvn -B clean compile'
            }
        }
        stage('Test') {
            steps {
                sh 'mvn -B test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }
        stage('Package') {
            steps {
                sh 'mvn -B -Dmaven.test.skip=true package'
                archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
            }
        }
        stage('Docker Image') {
            steps {
                sh 'docker build -t $IMAGE .'
            }
        }
        stage('Approval') {
            options {
                timeout(time: 10, unit: 'MINUTES')
            }
            steps {
                input message: "Deploy build #${BUILD_NUMBER} as shopcalc-143 on port 8143?", ok: 'Deploy'
            }
        }
        stage('Deploy') {
            steps {
                sh '''
                    docker rm -f $APP_NAME || true
                    docker run -d --name $APP_NAME --restart unless-stopped \
                      -p $APP_PORT:8080 -e REG_NO=$REG_NO $IMAGE
                '''
            }
        }
        stage('Smoke Test') {
            steps {
                sh '''
                    for i in $(seq 1 15); do
                      if curl -fsS http://localhost:8143/health; then break; fi
                      sleep 2
                    done
                    test "$(curl -fsS 'http://localhost:8143/score?x=5')" = "50"
                    test "$(curl -fsS 'http://localhost:8143/score?x=7')" = "70"
                    echo "Smoke test passed: score(5)=50 and score(7)=70"
                '''
            }
        }
    }

    post {
        success {
            echo "SUCCESS: ${IMAGE} is running as shopcalc-143 on port 8143"
        }
        failure {
            echo 'FAILED: open the red stage and read its log. The old container was not replaced unless Deploy already ran.'
        }
        always {
            sh 'docker image prune -f || true'
        }
    }
}
