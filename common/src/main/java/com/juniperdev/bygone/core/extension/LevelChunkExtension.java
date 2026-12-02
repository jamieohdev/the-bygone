package com.juniperdev.bygone.core.extension;

import com.juniperdev.bygone.common.weather.InvertedHeightmap;

public interface LevelChunkExtension {
    default InvertedHeightmap bygone$getInvertedHeightmap() {
        return null;
    }
}
