# Changelog

All notable changes to Texture Archive will be documented in this file.

## [Unreleased]

### Added

- Support for Minecraft 26.1.2 on Fabric and NeoForge.
- Historical block, item, and fluid variants.
- Historical water and lava propagation behavior.
- Historical fluid source heights.
- Historical fluid solidification products.
- Historical sponge absorption behavior and wet sponge variants.
- Extended historical block families.
- Dedicated creative inventory tabs.
- Demonstration of runtime procedural sprite modification using the brush on diorite.

### Changed

- Migrated configurable block and fluid behavior to Aneyra.
- Migrated extended block model generation to Aneyra.
- Migrated procedural sprite modification to Aneyra.
- Separated Aneyra into an independently maintained dependency.
- Standardized versioning and loader-specific artifact naming.

### Build and Distribution

- Separate Fabric and NeoForge distributions.
- Shared Aneyra source dependency for development.
- Compatibility with Aneyra's universal JAR.