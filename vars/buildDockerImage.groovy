#!/user/bin/env groovy

def call(String imageName) {

    return new Main(this).buildImage(imageName)

}