pipeline{
    agent any
    stages{
        stage('build'){
            steps{
                sh 'java -version'
                sh 'export PATH=/Users/SH20463135/Downloads/apache-maven-3.9.6/bin:$PATH'
                sh 'mvn -version'
                sh 'mvn package'
                deploy adapters: [tomcat9(credentialsId: '016cb2d9-6470-437d-b61b-eabcdc24909d', path: '', url: 'http://localhost:8081/')], contextPath: 'movielibrary', war: '**/*.war'
            }

        }
    }
}