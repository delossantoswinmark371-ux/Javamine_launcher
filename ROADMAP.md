# JAVAMINE LAUNCHER Development Roadmap

## Phase 0: Foundation

- [x] Establish repository and project structure
- [x] Add Android application shell
- [x] Add platform-neutral core models and manifest parser
- [ ] Configure Android SDK build environment
- [ ] Add CI build and test jobs

## Phase 1: Version Management

- [ ] Fetch and cache Mojang version manifests
- [ ] Show release, snapshot, old-alpha, and old-beta versions
- [ ] Download and verify Minecraft libraries and assets
- [ ] Resolve Java runtime requirements
- [ ] Install and launch isolated game versions

## Phase 2: Accounts

- [ ] Microsoft OAuth device-code or browser authentication
- [ ] Xbox Live and Minecraft services authentication
- [ ] Secure Android credential storage
- [ ] Multi-account support
- [ ] Offline/profile fallback

## Phase 3: Mod Loaders

- [ ] Fabric profile and library resolution
- [ ] Forge installer integration
- [ ] NeoForge integration
- [ ] Loader/profile conflict reporting
- [ ] Per-version loader isolation

## Phase 4: Mods and Integrations

- [ ] Local `.jar` mod importing
- [ ] Enable, disable, update, and remove mods
- [ ] Modrinth search, metadata, and downloads
- [ ] CurseForge search, metadata, and downloads
- [ ] Dependency, Minecraft version, and loader compatibility checks

## Phase 5: Android Experience

- [ ] Custom Compose interface and loading screen
- [ ] Download/launch progress and diagnostics
- [ ] Storage and RAM controls
- [ ] Battery and thermal-aware launch policy
- [ ] Android ABI and architecture selection

## Phase 6: Linux-Kernel Foundation

- [ ] Document runtime isolation requirements
- [ ] Prototype container/service boundary
- [ ] Integrate a Linux-based runtime path when Android devices permit it
- [ ] Gradually replace Android process assumptions

## Current milestone

Milestone 1 will deliver a branded Android shell and a tested core model for Minecraft versions and launch profiles. Runtime execution is intentionally not considered complete until Mojang metadata, Java runtime, libraries, assets, and process launch are implemented and verified.
