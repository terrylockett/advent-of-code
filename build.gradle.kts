import org.gradle.api.tasks.testing.Test

plugins {
    id("create-new-module")
}
subprojects {
    tasks.withType<Test>().configureEach {
        val isExplicitlyRequested = gradle.startParameter.taskNames.any {
            it.startsWith("${project.path}:")
        }

        if (!isExplicitlyRequested) {
            enabled = false
        }
    }
}
