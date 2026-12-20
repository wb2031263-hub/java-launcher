plugins {
    `java-library`
}

dependencies {
    implementation(project(":shared"))
    implementation(project(":networking"))
    implementation("com.google.code.gson:gson:2.11.0")
    implementation("org.xerial:sqlite-jdbc:3.47.1.0")
    implementation("org.slf4j:slf4j-nop:2.0.16")
}
