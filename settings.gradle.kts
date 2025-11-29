pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}
dependencies {
    implementation 'com.google.android.material:material:1.4.0'
    implementation 'com.google.code.ksoap2-android:ksoap2-android:3.6.4'
}
rootProject.name = "SOAPCompteApp"
include(":app")
 