#! /user/bin/env groovy

class Main {

    def script

    Main(script) {
        echo "Building "
        this.script = script
    }

    def buildImage(String imageName) {
        script.echo "Building docker image..."
        script.sh "docker build -t $imageName ."
    }

    def dockerLogin(String username, String password) {
        script.echo "Logging into docker..."
        script.sh "echo $username | docker login -u $password --password-stdin"
    }

    def pushImage(String imageName) {
        script.echo "Pushing docker image..."
        sh "docker push $imageName"
    }
}