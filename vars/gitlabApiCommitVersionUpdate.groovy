#!/user/bin/env groovy

def call(String gitRepoUrl, String branchName) {
    withCredentials([usernamePassword(credentialsId: 'gitlab-credentials', usernameVariable: 'GIT_USER', passwordVariable: 'GIT_PWD')]){
        return new Main(this).gitlabApiCommitVersionUpdate(env.GIT_USER, env.GIT_PWD, gitRepoUrl, branchName)
    }
}
