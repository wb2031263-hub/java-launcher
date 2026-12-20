# Java Launcher v1.0.0 — Official Verification Repository

> **Notice:** Source code is kept private to protect ownership and prevent unauthorized copying or rebranding.  
> This repository publishes the **All Rights Reserved** license, full security & network disclosures, verified third-party dependencies, build scripts, and official release checksums so users can verify official downloads.

## Overview

Java Launcher is a lightweight desktop launcher for Minecraft Java Edition (1.11 through Latest) supporting:

- Vanilla, Fabric, and Forge isolated instances
- Official Microsoft OAuth Device Code login and optional Offline profiles
- Isolated per-version Mods, Texture Packs, Resource Packs, and Worlds management
- Per-account 3D Skin & Cape Cosmetics studio (with local in-game rendering)
- Multiplayer server list with live TCP Server List Ping
- Six selectable color themes and performance-tuned JVM profiles (Java 21+)

## Modules Included in Official Builds

| Module | Responsibility |
| :--- | :--- |
| `shared` | Core domain records (MinecraftProfile, LoaderType, PerformanceProfile) and OS-safe directory path resolution for isolated game instances. |
| `launcher-ui` | Lightweight JavaFX 21 dark-themed desktop interface with live Mojang version browsing (1.11 to latest), 3D Cosmetics Studio, Multiplayer server browser, Fabric/Forge Mods tab, FPS Engine tuning, Microsoft/offline login, real Minecraft launching, console output, Accounts, and Settings. |
| `settings` | JSON-persisted RAM allocation, FPS PerformanceProfile, options.txt & Modrinth FPS auto-optimization toggles, Java executable selection, custom game directory, theme, language, download, update, and launch preferences. |
| `networking` | Java 21 HttpClient wrapper for backend API requests, JSON payloads, and atomic file downloads. |
| `authentication` | Independent client account registration, PBKDF2-HMAC-SHA256 password hashing, SQLite storage, recovery keys, and session tokens. |
| `account-manager` | Multi-account session switching, profile management, and separate Minecraft ownership link storage. |
| `version-manager` | Live Mojang version manifest parser (1.11 to latest), concurrent SHA-1 client/library/asset downloader, and isolated profile storage. |
| `game-launcher` | Microsoft OAuth2 Device Code authentication, offline test credentials, FPS options.txt optimizer, ZGC/G1GC performance profile injection, Maven/Vanilla classpath builder, native extraction, and crash diagnostics. |
| `fabric-manager` | Installs Fabric Loader and Minecraft Forge builds across 1.11–latest, merges loader profiles onto vanilla manifests, installs Modrinth Insane FPS packs (Sodium/Embeddium/Lithium/FerriteCore), and manages .jar mods. |
| `cosmetics` | PNG skin (Classic 4px / Slim 3px) and 64x32 cape validator/uploader, Mojang username skin import, procedural starter assets, interactive 3D JavaFX player model preview, local/cloud sync, and per-instance launch export. |
| `cosmetics-agent` | Isolated JVM -javaagent and bootstrap HTTP asset server that injects launcher skins and capes into Authlib across Minecraft 1.11–latest for Vanilla, Fabric, and Forge. |
| `multiplayer` | Per-account server list persistence, live Minecraft TCP Server List Ping (SRV lookup, MOTD, player count, latency, PNG favicon), and direct server connection launch. |

## Repository Contents (No Source Code)

- `LICENSE` — All Rights Reserved proprietary license
- `README.md` — Overview and release verification instructions
- `SECURITY.md` — Exact network domains, local data storage, and privacy disclosures
- `DEPENDENCIES.md` — Verified third-party Maven Central dependencies and versions
- `CHECKSUMS.txt` — Record SHA-256 hashes for every official release binary
- `build.gradle.kts`, `settings.gradle.kts`, `gradle.properties` — Gradle configuration
- `*/build.gradle.kts` — Exact per-module dependency declarations

## How to Verify Your Download

Before running any downloaded release binary (`JavaLauncher.exe` or archive):

1. Only download from the official GitHub **Releases** page of this repository.
2. Verify its SHA-256 hash in PowerShell matches `CHECKSUMS.txt`:

```powershell
Get-FileHash .\JavaLauncher.exe -Algorithm SHA256
```

3. Optionally upload the downloaded release file to [VirusTotal](https://www.virustotal.com/) to scan across antivirus engines.
4. Review `SECURITY.md` and `DEPENDENCIES.md` for every domain and library used by the launcher.

## Prerequisites

- Windows 10 or Windows 11 (64-bit)
- Java JDK 21 or newer (e.g., Eclipse Adoptium Temurin 21+)

## License

Copyright (c) 2026. **All Rights Reserved.** See `LICENSE` for full terms.
