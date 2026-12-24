package com.juniperdev.bygone.core.datagen;

import com.google.gson.JsonObject;
import net.minecraft.data.PackOutput;

public class ModLanguageProvider extends ModDataProvider {
    public ModLanguageProvider(PackOutput output) {
        super(output, PackOutput.Target.RESOURCE_PACK, "English translations");
    }

    @Override
    protected void generate() {
        JsonObject entries = new JsonObject();
        input("lang/en_us.lang").lines().filter(line -> !line.isBlank()).forEach(line -> {
            int split = line.indexOf('=');
            if (split < 1) throw new IllegalArgumentException("Invalid translation in en_us " + line);

            String key = line.substring(0, split);
            if (entries.has(key)) throw new IllegalStateException("Duplicate translation in en_us " + key);
            entries.addProperty(key, line.substring(split + 1));
        });
        this.save("lang/en_us", entries);
    }
}
