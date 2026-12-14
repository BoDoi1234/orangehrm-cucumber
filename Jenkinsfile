pipeline {
    agent any

    tools {
        jdk 'JDK27'
        maven 'Maven3'
    }

    parameters {
        string(name: 'BRANCH', defaultValue: 'main', description: 'Git branch to run tests from (e.g., main, develop, feature/login)')
        choice(name: 'BROWSER', choices: ['chrome', 'firefox', 'edge'], description: 'Target test browser')
        choice(name: 'HEADLESS', choices: ['true', 'false'], description: 'Run browser in headless mode')
        choice(name: 'ENVIRONMENT', choices: ['dev', 'staging', 'production'], description: 'Target environment')
        choice(name: 'LANGUAGE', choices: ['english', 'vietnamese', 'chinese'], description: 'Application Language')
        choice(name: 'PLATFORM', choices: ['desktop', 'mobile', 'api'], description: 'Target platform')
        string(name: 'CUCUMBER_TAGS', defaultValue: '@smoke', description: 'Cucumber tag expression')
    }

    triggers {
        cron('0 2 * * *')
    }

    options {
        buildDiscarder(logRotator(numToKeepStr: '30'))
        timestamps()
    }

    stages {
        stage('Checkout SCM') {
            steps {
                checkout scm
            }
        }

        stage('Build & Compile') {
            steps {
                bat "mvn clean compile"
            }
        }

        stage('Run Tests') {
            steps {
                catchError(buildResult: 'SUCCESS', stageResult: 'UNSTABLE') {
                    bat """
                        mvn test -Dbrowser=${params.BROWSER} -Dheadless=${params.HEADLESS} -Dlanguage=${params.LANGUAGE} -Dplatform=${params.PLATFORM} -DtestedEnv=${params.ENVIRONMENT} -Dcucumber.filter.tags="${params.CUCUMBER_TAGS}"
                    """
                }
            }
        }

        stage('Rerun Failed Tests') {
            steps {
                script {
                    def rerun = readFile('target/rerun.txt').trim()
                    echo rerun

                    if (fileExists('target/rerun.txt') && rerun.length() > 0) {
                        bat """
                            mvn test -Dbrowser=${params.BROWSER} -Dheadless=${params.HEADLESS} -Dlanguage=${params.LANGUAGE} -Dplatform=${params.PLATFORM} -DtestedEnv=${params.ENVIRONMENT} -Dcucumber.features='${rerun}'
                        """
                    }
                }
            }
        }
    }

    post {
        always {
            allure([
                    includeProperties: true,
                    jdk: '',
                    properties: [],
                    reportBuildPolicy: 'ALWAYS',
                    results: [[path: 'target/allure-results']]
                ])
        }
    }
}