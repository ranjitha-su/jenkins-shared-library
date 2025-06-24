#!/user/bin/env groovy

def call() {
    echo "Pushing image to docker hub private repository..."
    sh 'docker push ranjithasu/java-maven-app:1.0'
}