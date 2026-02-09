#! /user/bin/env groovy

class Main {

    def script

    Main(script) {
        this.script = script
        script.echo "Building a pipeline for branch ${script.GIT_BRANCH}"
    }

    def runMavenTests() {
        script.echo "Building docker image..."
        script.sh "mvn test"
    }

    def incrementMavenAppVersion() {
        script.echo "Increment maven app version"
        script.sh "mvn build-helper:parse-version versions:set -DnewVersion=\\\${parsedVersion.majorVersion}.\\\${parsedVersion.minorVersion}.\\\${parsedVersion.nextIncrementalVersion} versions:commit"
    }

    def buildMavenJar() {
        script.echo "Building docker image..."
        script.sh "mvn clean package"
    }

    def buildImage(String imageName) {
        script.echo "Building docker image..."
        script.sh "docker build -t $imageName ."
    }

    def dockerLogin(String username, String password) {
        script.echo "Logging into docker..."
        script.sh "echo $password | docker login -u $username --password-stdin"
    }

    def gitlabApiCommitVersionUpdate(String gitUser, String gitPwd, String gitRepoUrl, String branchName) {
        script.echo "Commit app version update..."
        def encodedPass = URLEncoder.encode(gitPwd, "UTF-8")
        sh """
        git config --global user.email \\"jenkins@example.com\\"
        git config --global user.name \\"Jenkins\\"
        git branch
        git remote set-url origin https://$gitUser:$encodedPass@$gitRepoUrl
        git add .
        git commit -m "jenkins-ci: Incrementing app version"
        git push origin HEAD:${branchName}
        """

    }

    def pushImage(String imageName) {
        script.echo "Pushing docker image..."
        script.sh "docker push $imageName"
    }


}