package com.javamine.core.model;

import java.util.Objects;

public record LaunchProfile(
    String name,
    String minecraftVersionId,
    ModLoader modLoader,
    String loaderVersion,
    int allocatedMemoryMb
) {
    public LaunchProfile {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(minecraftVersionId, "minecraftVersionId");
        Objects.requireNonNull(modLoader, "modLoader");
        if (name.isBlank()) {
            throw new IllegalArgumentException("Profile name must not be blank");
        }
        if (minecraftVersionId.isBlank()) {
            throw new IllegalArgumentException("Minecraft version id must not be blank");
        }
        if (allocatedMemoryMb < 512 || allocatedMemoryMb > 16384) {
            throw new IllegalArgumentException("Allocated memory must be between 512 and 16384 MB");
        }
        if (modLoader != ModLoader.VANILLA
            && (loaderVersion == null || loaderVersion.isBlank())) {
            throw new IllegalArgumentException(modLoader.name() + " requires a loader version");
        }
    }

    public LaunchProfile(String name, String minecraftVersionId) {
        this(name, minecraftVersionId, ModLoader.VANILLA, null, 2048);
    }
}
