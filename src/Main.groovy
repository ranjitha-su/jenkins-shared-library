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

    def pushImage(String imageName) {
        script.echo "Pushing docker image..."
        script.sh "docker push $imageName"
    }
}