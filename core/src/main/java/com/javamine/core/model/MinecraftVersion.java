package com.javamine.core.model;

import java.util.Objects;

public record MinecraftVersion(
    String id,
    MinecraftVersionType type,
    String manifestUrl,
    String releaseTime,
    String sha1
) {
    public MinecraftVersion {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(manifestUrl, "manifestUrl");
        if (id.isBlank()) {
            throw new IllegalArgumentException("Minecraft version id must not be blank");
        }
        if (manifestUrl.isBlank()) {
            throw new IllegalArgumentException("Minecraft manifest URL must not be blank");
        }
    }
}
