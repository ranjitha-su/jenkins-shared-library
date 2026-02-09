#!/user/bin/env groovy

def call() {
    echo "Running maven tests... "
    return new Main(this).runMavenTests()
}