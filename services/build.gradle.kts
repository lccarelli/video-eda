plugins {
    kotlin("jvm") version "2.5.0" apply false
    kotlin("plugin.spring") version "2.5.0" apply false
    id("org.springframework.boot") version "4.2.0" apply false
    id("org.jlleitschuh.gradle.ktlint") version "15.0.0" apply false
    id("org.sonarqube") version "7.6.0.18749"
}

sonar {
    properties {
        property("sonar.projectKey", "video-eda")
        property("sonar.projectName", "video-eda")
    }
}

project(":videos") {
    sonar {
        properties {
            property("sonar.coverage.jacoco.xmlReportPaths", "build/reports/jacoco/test/jacocoTestReport.xml")
        }
    }
}

subprojects {
    repositories { mavenCentral() }
}
