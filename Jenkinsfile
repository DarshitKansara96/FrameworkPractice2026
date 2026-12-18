pipeline {
   
   agent any
     
     parameters {
       choice(
       name: "BROWSER",
       choices: ["chrome" , "firefox"],
       description: "Select Browser for test execution"
       )
       
       choice(
       name: "ENVIRONMENT",
       choices: ["QA" , "Staging"],
       description: "choose environment for test execution"
       )
       
       choice(
       name: "TEST_SUITE",
       choices: ["Smoke" , "Regression"],
       description: "Select test group to be executed"
       )
      }
   
   stages {
     stage('Build and Test') {
       steps {
         bat "mvn clean test -Dbrowser=${params.BROWSER} -Denvironment=${params.ENVIRONMENT} -DtestSuite=${params.TEST_SUITE}"
         echo 'Build and Test execution completed'
         }
        }
       } 
     post {
      always {
       echo 'Pipeline execution completed'
       
       junit 'target/surefire-reports/*.xml'
       
       archiveArtifacts artifacts: "Reports/**,logs/**,results/screenshots/**" , allowEmptyArchive: true
       }
      }   
       }
      
         