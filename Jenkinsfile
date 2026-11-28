pipeline {
	agent any

	triggers {
		githubPush()
	}

	environment {
		SPRING_DATASOURCE_URL = 'jdbc:mysql://mysql-db:3306/test_db?createDatabaseIfNotExist=true'
		IMAGE_NAME = 'xyasscoderx/medyassinebenaoun-3c-acc1-gestionprojets'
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
				    sh 'mvn -B clean package -DskipTests'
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
		stage('Docker Build') {             
                        steps {
                                dir('backend') {
                                        sh 'docker build -t $IMAGE_NAME:latest .'
                                }
                        }
                }
		
                stage('Docker Push') {              
                        steps {
                                withCredentials([usernamePassword(credentialsId: 'dockerhub', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                                        sh 'echo $DOCKER_PASS | docker login -u $DOCKER_USER --password-stdin'
                                        sh 'docker push $IMAGE_NAME:latest'
                                }
                        }
                }
	}

	post {
		success {
			withCredentials([string(credentialsId: 'discord-webhook', variable: 'DISCORD_URL')]) {
				sh 'curl -s --form-string "content=✅ Pipeline $JOB_NAME : build #$BUILD_NUMBER réussi" "$DISCORD_URL"'
			}
		}
		failure {
			withCredentials([string(credentialsId: 'discord-webhook', variable: 'DISCORD_URL')]) {
				sh 'curl -s --form-string "content=❌ Pipeline $JOB_NAME : build #$BUILD_NUMBER échoué" "$DISCORD_URL"'
			}
		}
	}
}
