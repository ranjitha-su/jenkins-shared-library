#!/user/bin/env groovy

def call(String imageName) {
    echo "Pushing image to docker hub private repository..."
    sh "docker push $imageName"
    // ranjithasu/java-maven-app:1.0
}