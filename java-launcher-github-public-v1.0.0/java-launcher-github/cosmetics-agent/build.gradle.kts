plugins {
    `java-library`
}

dependencies {
    implementation("org.ow2.asm:asm:9.7.1")
}

tasks.jar {
    archiveFileName.set("cinnabar-cosmetics-agent.jar")
    exclude("com/cinnabar/cosmetics/runtime/**")
    manifest {
        attributes(
            "Premain-Class" to "com.cinnabar.cosmetics.agent.CosmeticsAgent",
            "Can-Redefine-Classes" to "true",
            "Can-Retransform-Classes" to "true"
        )
    }
}

tasks.register<Jar>("bridgeJar") {
    archiveFileName.set("cinnabar-cosmetics-bridge.jar")
    from(sourceSets.main.get().output)
    include("com/cinnabar/cosmetics/runtime/**")
}
