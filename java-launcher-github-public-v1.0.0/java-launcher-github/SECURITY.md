# Security & Privacy Disclosure

This document discloses **exactly** what Java Launcher accesses on your computer and over the network so users can verify its behavior.

## What Java Launcher Does NOT Do

- No telemetry, analytics, crash-reporting beacons, or ad networks
- No background services, Windows Registry startup persistence, or hidden installers
- No cryptocurrency miners or remote command execution
- No third-party credential relays — Microsoft login goes directly to official Microsoft & Mojang servers

## Exact External Network Endpoints

| Purpose | Domains Contacted |
| :--- | :--- |
| Mojang Version Manifests & Assets | `piston-meta.mojang.com`, `libraries.minecraft.net`, `resources.download.minecraft.net` |
| Mojang Account & Skin Lookup | `api.mojang.com`, `sessionserver.mojang.com`, `api.minecraftservices.com` |
| Microsoft Xbox Live OAuth (Device Code) | `login.microsoftonline.com`, `user.auth.xboxlive.com`, `xsts.auth.xboxlive.com`, `auth.xboxlive.com` |
| Fabric & Forge Loaders | `meta.fabricmc.net`, `maven.fabricmc.net`, `files.minecraftforge.net`, `maven.minecraftforge.net` |
| FPS Optimization Mods (User-Triggered) | `api.modrinth.com` |
| Build Dependencies (Build Time Only) | `repo1.maven.org`, `services.gradle.org` (Gradle 9.1.0 wrapper if absent) |
| Local Cosmetics Asset Bridge | `127.0.0.1` (loopback only, never exposed outside your PC) |

In addition, when a user pings or joins a Minecraft server inside the Multiplayer tab, the launcher connects directly to the server address entered by the user.

## Local Storage Locations

All user data stays locally on your PC under:

```text
%APPDATA%\.cinnabar-client\
```

This directory stores launcher settings, the local account SQLite database (passwords hashed with PBKDF2-HMAC-SHA256), isolated Minecraft version instances, mods, resource/texture packs, worlds, saved servers, and custom skins/capes.

## In-Game Cosmetics Agent Notice

To render custom local skins and capes inside Minecraft (which ignores loose PNG files on disk), the launcher attaches a small local Java instrumentation agent (`cinnabar-cosmetics-agent.jar`) with a loopback-only HTTP server (`127.0.0.1`) to the Minecraft JVM process at launch.

- It only serves `skin.png` and `cape.png` from the active instance's `cinnabar-cosmetics/` folder.
- It only hooks Mojang Authlib texture lookup methods for the local player.
- It uses no external servers and collects no data.

Because unsigned desktop launchers and JVM agents can occasionally trigger **false-positive heuristic warnings** on some antivirus scanners, always compare your file's SHA-256 checksum against `CHECKSUMS.txt` in the official GitHub Release.

## Reporting Security Issues

If you discover a security concern or unexpected behavior, please open a private security advisory on GitHub or contact the repository maintainer directly.
