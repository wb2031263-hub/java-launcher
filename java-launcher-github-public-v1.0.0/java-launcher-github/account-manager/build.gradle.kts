plugins {
    `java-library`
}

dependencies {
    implementation(project(":shared"))
    implementation(project(":settings"))
    api(project(":authentication"))
    implementation(project(":networking"))
    implementation("com.google.code.gson:gson:2.11.0")
}
