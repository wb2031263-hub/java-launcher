plugins {
    `java-library`
}

val asmDep by configurations.creating {
    isTransitive = false
}

dependencies {
    implementation(project(":shared"))
    implementation(project(":settings"))
    implementation(project(":networking"))
    implementation(project(":authentication"))
    implementation(project(":account-manager"))
    implementation(project(":version-manager"))
    implementation("com.google.code.gson:gson:2.11.0")
    asmDep("org.ow2.asm:asm:9.7.1")
}

tasks.processResources {
    dependsOn(":cosmetics-agent:jar", ":cosmetics-agent:bridgeJar")
    from(project(":cosmetics-agent").tasks.named("jar")) {
        into("cinnabar-agent")
        rename { "cinnabar-cosmetics-agent.jar" }
    }
    from(project(":cosmetics-agent").tasks.named("bridgeJar")) {
        into("cinnabar-agent")
        rename { "cinnabar-cosmetics-bridge.jar" }
    }
    from(asmDep) {
        into("cinnabar-agent")
        rename { "asm.jar" }
    }
}
