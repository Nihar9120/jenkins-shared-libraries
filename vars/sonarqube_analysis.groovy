
def call(String SonarQubeApi, String ProjectName, String ProjectKey) {
    def scannerHome = tool 'Sonar'

    withSonarQubeEnv("${SonarQubeApi}") {
        sh """
            ${scannerHome}/bin/sonar-scanner \
            -Dsonar.projectName=${ProjectName} \
            -Dsonar.projectKey=${ProjectKey} \
            -X
        """
    }
}
