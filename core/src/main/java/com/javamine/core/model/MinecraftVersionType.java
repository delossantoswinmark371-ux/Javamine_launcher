package com.javamine.core.model;

public enum MinecraftVersionType {
    RELEASE("release"),
    SNAPSHOT("snapshot"),
    OLD_ALPHA("old_alpha"),
    OLD_BETA("old_beta");

    private final String manifestValue;

    MinecraftVersionType(String manifestValue) {
        this.manifestValue = manifestValue;
    }

    public String manifestValue() {
        return manifestValue;
    }

    public static MinecraftVersionType fromManifestValue(String value) {
        if (value == null) {
            return RELEASE;
        }
        for (MinecraftVersionType type : values()) {
            if (type.manifestValue.equals(value)) {
                return type;
            }
        }
        return RELEASE;
    }
}
