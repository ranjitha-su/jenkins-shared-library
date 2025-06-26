#!/user/bin/env groovy

def call() {
    withCredentials([string(credentialsId: 'gitlab-token-credentials', variable: 'GITLAB_TOKEN')]){
        return new Main(this).gitlabApi()
    }
}

