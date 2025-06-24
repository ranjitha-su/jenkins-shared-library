#!/user/bin/env groovy

def call() {
    echo "Logging into docker."
    script {
        withCredentials ([usernamePassword(credentialsId: 'docker-hub-credentials', usernameVariable: 'USR', passwordVariable: 'PWD')]){
            sh "echo ${PWD} | docker login -u ${USR} --password-stdin"
        }
    }
}