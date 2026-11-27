pipeline {
	agent any

	environment {
		SPRING_DATASOURCE_URL = 'jdbc:mysql://mysql-db:3306/test_db?createDatabaseIfNotExist=true'
	}

	stages{
	    stage('Checkout') {
					steps {
					    git branch: 'main', url: 'https://github.com/YASSCODER/3C-ACC1-MedYassineBenAoun.git'
					}
		}

		stage('Build'){
		    steps {
				dir('backend'){
				    sh 'mvn -B clean compile'
				}
			}
		}

		stage('Tests') {
		    steps{
				dir('backend'){
						sh 'mvn -B test'
				}
			}
		}

		stage('SonarQube') {
		    steps{
				dir('backend'){
				    withSonarQubeEnv('sonarqube'){
						sh 'mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=3C-ACC1-MedYassineBenAoun'
					}
				}
			}
		}
	}
}
