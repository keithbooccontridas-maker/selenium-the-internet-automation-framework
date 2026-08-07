pipeline {
    agent any
    
    tools {
        maven 'Maven'
        jdk 'JDK 17'
    }
    
    environment {
        BROWSER = 'chrome'
        ENVIRONMENT = 'qa'
        MAVEN_OPTS = '-Xmx1024m'
    }
    
    stages {
        stage('Clean Workspace') {
            steps {
                cleanWs()
            }
        }
        
        stage('Checkout') {
            steps {
                git branch: 'main', url: 'https://github.com/keithcontridas/selenium-automation-framework.git'
            }
        }
        
        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }
        
        stage('Install Dependencies') {
            steps {
                sh 'mvn dependency:resolve'
            }
        }
        
        stage('Run Tests') {
            steps {
                script {
                    try {
                        sh "mvn clean test -Dbrowser=${BROWSER} -Denvironment=${ENVIRONMENT}"
                    } catch (Exception e) {
                        currentBuild.result = 'UNSTABLE'
                        echo "Tests failed but continuing to generate reports"
                    }
                }
            }
        }
        
        stage('Generate Reports') {
            steps {
                echo 'Reports are generated in target/reports directory'
            }
        }
        
        stage('Publish Reports') {
            steps {
                publishHTML([
                    reportDir: 'reports',
                    reportFiles: 'SparkReport.html',
                    reportName: 'Extent Report',
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    allowMissing: true
                ])
            }
        }
        
        stage('Archive Artifacts') {
            steps {
                archiveArtifacts artifacts: 'reports/**/*', allowEmptyArchive: true
                archiveArtifacts artifacts: 'logs/**/*', allowEmptyArchive: true
            }
        }
    }
    
    post {
        always {
            echo 'Pipeline execution completed'
            junit testResults: 'target/surefire-reports/**/*.xml', allowEmptyResults: true
        }
        
        success {
            echo 'Pipeline executed successfully'
        }
        
        failure {
            echo 'Pipeline execution failed'
        }
        
        unstable {
            echo 'Pipeline execution unstable - tests failed'
        }
    }
}
