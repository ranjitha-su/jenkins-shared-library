#!/user/bin/env groovy

def call() {
    withCredentials ([script.usernamePassword(credentialsId: 'docker-hub-credentials', usernameVariable: 'USR', passwordVariable: 'PWD')]){
        return new Main(this).dockerLogin(env.USR, env.PWD)
    }
}