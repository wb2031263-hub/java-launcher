plugins {
    `java-library`
}

dependencies {
    implementation(project(":shared"))
    implementation(project(":settings"))
    implementation(project(":account-manager"))
    implementation("com.google.code.gson:gson:2.11.0")
}
