package com.javamine.core.version;

import com.javamine.core.model.MinecraftVersion;

import java.util.List;

public interface MinecraftVersionRepository {
    List<MinecraftVersion> getVersions() throws Exception;
}
