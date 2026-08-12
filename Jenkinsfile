pipeline{
    agent any
    stages{
        Stage('Checkout'){
            steps{
                echo"Cloning repo..."
                git branch:'main',url:"https://github.com/Siri653/devopsweek5"
            }
        }
    stage('Compile'){
        steps{
            echo"Compile"
            bat'javac Factorial.java TestFact.java TestFact.java'
        }
    }
    stage('Test'){
        steps{
            echo"Test"
            bat'java Factorial'
        }
    }
    stage('Run'){
        steps{
            echo"Run"
            bat'java Factorial'
        }
    }
    stage('Package JAR'){
        steps{
            echo"Build"
            bat'java cfm factorial.jar manifest.txt Factorial.class'
        }
    }
    stage('Archive JAR'){
        steps{
            echo"Deploy"
            archive Artifacts artifacts:'factorial.jar'
        } 
    }
}
post{
    success{
        echo 'Build,test,reun & JAR creation successful and artifact is ready!'
    }
    failure{
        echo 'Build or test failed!'
    }
}
}