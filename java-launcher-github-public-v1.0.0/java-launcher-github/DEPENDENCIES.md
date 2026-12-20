# Verified Third-Party Dependencies

All third-party libraries used by Java Launcher are declared in the Gradle `*.gradle.kts` files included in this repository and resolved strictly from **Maven Central** (`repo1.maven.org`).

| Group & Artifact | Version | Used By | Purpose |
| :--- | :--- | :--- | :--- |
| `org.openjfx:javafx-base` | `21.0.5` | `launcher-ui` | JavaFX core runtime |
| `org.openjfx:javafx-graphics` | `21.0.5` | `launcher-ui` | Desktop windowing & 3D skin preview |
| `org.openjfx:javafx-controls` | `21.0.5` | `launcher-ui` | Desktop UI controls |
| `com.google.code.gson:gson` | `2.11.0` | Multiple modules | JSON parsing for settings & Mojang/Modrinth manifests |
| `org.xerial:sqlite-jdbc` | `3.47.1.0` | `authentication` | Local SQLite database for client accounts |
| `org.slf4j:slf4j-nop` | `2.0.16` | `authentication` | No-op logger binding for SQLite JDBC |
| `org.ow2.asm:asm` | `9.7.1` | `cosmetics-agent`, `game-launcher` | Isolated bytecode hooks for in-game local cape/skin rendering |

## Build Tooling

- **Java Bytecode Target:** Java 21 (`options.release = 21`, runs on JDK 21–25)
- **Gradle Version:** `9.1.0` (official distribution from `services.gradle.org`)
