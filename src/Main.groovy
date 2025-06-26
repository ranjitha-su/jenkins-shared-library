#! /user/bin/env groovy

class Main {

    def script

    Main(script) {
        this.script = script
        script.echo "Building a pipeline for branch ${script.GIT_BRANCH}"
    }

    def buildImage(String imageName) {
        script.echo "Building docker image..."
        script.sh "docker build -t $imageName ."
    }

    def dockerLogin(String username, String password) {
        script.echo "Logging into docker..."
        script.sh "echo $password | docker login -u $username --password-stdin"
    }

    def gitlabApiCommitVersionUpdate() {
        script.echo "Commit app version update..."
        script.sh "git config --global user.email \"jenkins@example.com\""
        script.sh "git config --global user.name \"Jenkins\""
        script.sh "git branch"
        script.sh "git remote set-url origin https://${script.GIT_USER}:${script.GIT_PWD}@gitlab.com/ranjitha-su-group/java-maven-app.git"
        script.sh "echo ${script.GIT_USER}:${script.GIT_PWD}"
        script.sh "git add ."
        script.sh 'git commit -m "jenkins-ci: Incrementing app version"'
        script.sh "git push origin HEAD:jenkins-gitlab-api"
    }

    def pushImage(String imageName) {
        script.echo "Pushing docker image..."
        script.sh "docker push $imageName"
    }
}