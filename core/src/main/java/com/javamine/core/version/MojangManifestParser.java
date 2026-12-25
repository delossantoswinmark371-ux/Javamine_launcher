package com.javamine.core.version;

import com.javamine.core.model.MinecraftVersion;
import com.javamine.core.model.MinecraftVersionType;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class MojangManifestParser {
    private static final Pattern VERSION_PATTERN = Pattern.compile(
        "\\{[^{}]*?\"id\"\\s*:\\s*\"([^\"]+)\"[^{}]*?"
            + "\"type\"\\s*:\\s*\"([^\"]+)\"[^{}]*?"
            + "\"url\"\\s*:\\s*\"([^\"]+)\"[^{}]*?"
            + "\"sha1\"\\s*:\\s*\"([^\"]+)\"[^{}]*?"
            + "\"releaseTime\"\\s*:\\s*\"([^\"]+)\"[^{}]*?}",
        Pattern.DOTALL
    );

    private MojangManifestParser() {
    }

    public static List<MinecraftVersion> parse(String payload) {
        if (payload == null || payload.isBlank()) {
            throw new IllegalArgumentException("Manifest payload must not be blank");
        }

        List<MinecraftVersion> versions = new ArrayList<>();
        Matcher matcher = VERSION_PATTERN.matcher(payload);
        while (matcher.find()) {
            versions.add(new MinecraftVersion(
                matcher.group(1),
                MinecraftVersionType.fromManifestValue(matcher.group(2)),
                matcher.group(3),
                matcher.group(5),
                matcher.group(4)
            ));
        }
        return List.copyOf(versions);
    }
}
