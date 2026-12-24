package com.juniperdev.bygone.core.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.juniperdev.bygone.Bygone;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public abstract class ModDataProvider implements DataProvider {
    private final Path root;
    private final String name;
    private final Map<Path, JsonElement> files = new LinkedHashMap<>();

    protected ModDataProvider(PackOutput output, PackOutput.Target target, String name) {
        this.root = output.getOutputFolder(target);
        this.name = name;
    }

    protected abstract void generate();

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        this.files.clear();
        this.generate();
        return CompletableFuture.allOf(this.files.entrySet().stream()
                .map(entry -> DataProvider.saveStable(output, entry.getValue(), entry.getKey()))
                .toArray(CompletableFuture[]::new));
    }

    protected void save(String path, JsonElement value) {
        this.save(Bygone.id(path), value);
    }

    protected void save(ResourceLocation id, JsonElement value) {
        Path path = this.root.resolve(id.getNamespace()).resolve(id.getPath() + ".json");
        if (this.files.putIfAbsent(path, value) != null) throw new IllegalStateException("Duplicate resource " + id);
    }

    protected static String input(String path) {
        try {
            return Files.readString(Path.of(System.getProperty("bygone.datagen.input"), path));
        } catch (IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }

    protected static ResourceLocation id(String name) {
        return name.contains(":") ? ResourceLocation.parse(name) : Bygone.id(name);
    }

    protected static JsonObject object(Object... pairs) {
        if (pairs.length % 2 != 0) throw new IllegalArgumentException("Missing JSON property value");
        JsonObject object = new JsonObject();
        for (int i = 0; i < pairs.length; i += 2) {
            String key = (String) pairs[i];
            if (object.has(key)) throw new IllegalArgumentException("Duplicate JSON property " + key);
            object.add(key, json(pairs[i + 1]));
        }
        return object;
    }

    @SafeVarargs
    protected static <T> JsonArray array(T... values) {
        JsonArray array = new JsonArray();
        for (Object value : values) array.add(json(value));
        return array;
    }

    private static JsonElement json(Object value) {
        if (value instanceof JsonElement element) return element;
        if (value instanceof Boolean flag) return new JsonPrimitive(flag);
        if (value instanceof Number number) return new JsonPrimitive(number);
        if (value instanceof ResourceLocation || value instanceof String) return new JsonPrimitive(value.toString());
        throw new IllegalArgumentException("Unsupported JSON value " + value);
    }
}
