pipeline {
   
   agent any
   
   stages {
     stage('Build') {
       steps {
         bat 'mvn clean compile'
         echo 'Build completed'
         }
        }
      stage('Test') {
        steps {
          bat 'mvn test'
          echo 'Execute the test script'
        }
       }
       }
      } 
         