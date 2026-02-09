#!/user/bin/env groovy

def call(){
    return new Main(this).incrementMavenAppVersion()
}