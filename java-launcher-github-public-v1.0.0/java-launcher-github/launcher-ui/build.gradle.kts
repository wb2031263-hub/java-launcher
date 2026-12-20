plugins {
    application
}

val fxVersion = "21.0.5"
val osName = System.getProperty("os.name").lowercase()
val osArch = System.getProperty("os.arch").lowercase()
val fxPlatform = when {
    osName.contains("win") -> "win"
    osName.contains("mac") && (osArch.contains("aarch64") || osArch.contains("arm64")) -> "mac-aarch64"
    osName.contains("mac") -> "mac"
    else -> "linux"
}

dependencies {
    implementation(project(":shared"))
    implementation(project(":settings"))
    implementation(project(":networking"))
    implementation(project(":authentication"))
    implementation(project(":account-manager"))
    implementation(project(":version-manager"))
    implementation(project(":fabric-manager"))
    implementation(project(":game-launcher"))
    implementation(project(":cosmetics"))
    implementation(project(":multiplayer"))
    implementation("org.openjfx:javafx-base:$fxVersion:$fxPlatform")
    implementation("org.openjfx:javafx-graphics:$fxVersion:$fxPlatform")
    implementation("org.openjfx:javafx-controls:$fxVersion:$fxPlatform")
}

application {
    mainClass.set("com.cinnabar.launcher.LauncherMain")
    applicationDefaultJvmArgs = listOf(
        "-Xms64m",
        "-Xmx256m",
        "--enable-native-access=ALL-UNNAMED"
    )
}

tasks.jar {
    archiveFileName.set("launcher-ui.jar")
    manifest {
        attributes["Main-Class"] = "com.cinnabar.launcher.LauncherMain"
    }
}
