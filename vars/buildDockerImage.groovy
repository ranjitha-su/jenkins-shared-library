#!/user/bin/env groovy

def call() {
    echo "Building docker image..."
    sh 'docker build -t ranjithasu/java-maven-app:1.0 .'
}