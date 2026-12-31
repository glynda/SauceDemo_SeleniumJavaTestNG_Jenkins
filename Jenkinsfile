pipeline {
    agent any
    
    parameters {
        choice(
            name: 'BROWSER',
            choices: ['chrome', 'chromeheadless', 'edge', 'edgeheadless', 'firefox'],
            description: 'Select browser for test execution'
        )
        choice(
            name: 'TEST_SUITE',
            choices: ['Regression_Suite.xml', 'LoginTest'],
            description: 'Select test suite to run'
        )
    }
    
    options {
        timestamps()
        timeout(time: 30, unit: 'MINUTES')
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }
    
    environment {
        JAVA_HOME = "${env.JAVA_HOME}"
        MAVEN_HOME = "${env.MAVEN_HOME}"
    }
    
    stages {
        stage('Checkout') {
            steps {
                echo "Checking out code from repository..."
                checkout scm
            }
        }
        
        stage('Build') {
            steps {
                echo "Building project..."
                script {
                    if (isUnix()) {
                        sh 'mvn clean compile'
                    } else {
                        bat 'mvn clean compile'
                    }
                }
            }
        }
        
        stage('Run Tests') {
            steps {
                echo "Running tests with browser: ${params.BROWSER}"
                script {
                    try {
                        if (isUnix()) {
                            sh 'mvn clean test -Dbrowser="${BROWSER}"'
                        } else {
                            bat 'mvn clean test -Dbrowser=%BROWSER%'
                        }
                    } catch (Exception e) {
                        echo "Test execution failed: ${e.message}"
                        currentBuild.result = 'FAILURE'
                    }
                }
            }
        }
        
        stage('Publish Test Results') {
            steps {
                echo "Publishing test results..."
                junit testResults: 'target/surefire-reports/TEST-*.xml', 
                      allowEmptyResults: false
            }
        }
    }
    
    post {
        always {
            echo "Generating test report..."
            junit testResults: 'target/surefire-reports/TEST-*.xml', 
                  allowEmptyResults: true
            
            publishHTML([
                reportDir: 'target/surefire-reports',
                reportFiles: 'index.html',
                reportName: 'TestNG Report',
                keepAll: true
            ])
        }
        
        success {
            echo "✅ Tests passed successfully with browser: ${params.BROWSER}"
        }
        
        failure {
            echo "❌ Tests failed with browser: ${params.BROWSER}"
        }
        
        unstable {
            echo "⚠️ Tests are unstable"
        }
        
        cleanup {
            echo "Cleaning up workspace..."
            deleteDir()
        }
    }
}
