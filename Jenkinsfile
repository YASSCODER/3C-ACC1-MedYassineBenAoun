import com.sun.swing.internal.plaf.basic.resources.basic_pt_BR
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
	}
}
