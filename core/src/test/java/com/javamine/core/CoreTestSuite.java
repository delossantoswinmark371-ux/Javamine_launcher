package com.javamine.core;

import com.javamine.core.model.LaunchProfile;
import com.javamine.core.model.MinecraftVersion;
import com.javamine.core.model.MinecraftVersionType;
import com.javamine.core.model.ModLoader;
import com.javamine.core.version.MojangManifestParser;

import java.util.List;

public final class CoreTestSuite {
    private CoreTestSuite() {
    }

    public static void main(String[] args) {
        testVanillaProfile();
        testFabricProfileRequiresLoaderVersion();
        testManifestParser();
        System.out.println("CoreTestSuite: 3 tests passed");
    }

    private static void testVanillaProfile() {
        LaunchProfile profile = new LaunchProfile("Vanilla", "1.21.4");
        expect(profile.modLoader() == ModLoader.VANILLA, "vanilla loader");
        expect(profile.allocatedMemoryMb() == 2048, "default memory");
    }

    private static void testFabricProfileRequiresLoaderVersion() {
        try {
            new LaunchProfile("Fabric", "1.21.4", ModLoader.FABRIC, null, 2048);
            throw new AssertionError("Fabric profile should require a loader version");
        } catch (IllegalArgumentException expected) {
            // Expected validation result.
        }
    }

    private static void testManifestParser() {
        String payload = """
            {
              "latest": {"release": "1.21.4", "snapshot": "25w02a"},
              "versions": [
                {
                  "id": "1.21.4",
                  "type": "release",
                  "url": "https://example.test/1.21.4.json",
                  "sha1": "abc123",
                  "releaseTime": "2024-12-03T13:00:00+00:00"
                },
                {
                  "id": "25w02a",
                  "type": "snapshot",
                  "url": "https://example.test/25w02a.json",
                  "sha1": "def456",
                  "releaseTime": "2025-01-08T13:00:00+00:00"
                }
              ]
            }
            """;

        List<MinecraftVersion> versions = MojangManifestParser.parse(payload);
        expect(versions.size() == 2, "manifest version count");
        expect(versions.get(0).type() == MinecraftVersionType.RELEASE, "release type");
        expect(versions.get(1).type() == MinecraftVersionType.SNAPSHOT, "snapshot type");
    }

    private static void expect(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError("Failed: " + description);
        }
    }
}
