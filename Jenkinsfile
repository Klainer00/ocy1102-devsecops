pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                sh 'mkdir -p build && javac -d build hello.java HelloTest.java'
            }
        }

        stage('Test') {
            steps {
                sh 'java -cp build HelloTest'
            }
        }

        stage('Deploy') {
            steps {
                sh '''
                    java -cp build Hello > build/index.html
                    cp build/index.html /var/jenkins_home/demo-web/index.html
                '''
            }
        }
    }
}