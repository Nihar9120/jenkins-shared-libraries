def call(String SonarQubeApi, String ProjectName, String ProjectKey) {
    withSonarQubeEnv("${SonarQubeApi}") {
        sh "$sonar_Home/bin/sonar-scanner -DSonar.projectName=${ProjectName} -DSonar.projectKey=${ProjectKey} -X"
    }
}
