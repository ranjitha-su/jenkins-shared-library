#!/user/bin/env groovy

def call() {
    echo "Running tests..."
    sh 'mvn test'
}