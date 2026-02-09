#!/user/bin/env groovy

def call() {
    echo "Building application jar..."
    return new Main(this).buildMavenJar()
}