#! /user/bin/env groovy

class Main {

    def script
    Main(script) {
        this.script = script
    }

    def buildImage(String imageName) {
        script.echo "Building docker image..."
        script.sh "docker build -t $imageName ."
    }

    def dockerLogin(){
        script.echo "Logging into docker..."
        script.withCredentials ([script.usernamePassword(credentialsId: 'docker-hub-credentials', usernameVariable: 'USR', passwordVariable: 'PWD')]){
            script.sh 'echo ${script.PWD} | docker login -u ${script.USR} --password-stdin'
        }
    }

    def pushImage(String imageName) {
        script.echo "Pushing docker image..."
        sh "docker push $imageName"
    }
}