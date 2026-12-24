package com.juniperdev.bygone.common.weather.weather_types;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.common.weather.BygoneWeather;
import com.juniperdev.bygone.core.registry.BGEntityTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.Level;

public class HauntingsCategoryHolder {
    public static final String CATEGORY_NAME = "bygone:hauntings_mobs";
    public static final int CATEGORY_MOB_CAP = 70;
    public static final boolean CATEGORY_FRIENDLY = false;
    public static final boolean CATEGORY_PERSISTENT = false;
    public static final int CATEGORY_DESPAWN_RANGE = 64;

    public static final MobCategory HAUNTING_MOB_CATEGORY = MobCategory.valueOf("BYGONE_HAUNTINGS_MOB");
    private static final ResourceLocation HAUNTINGS_LOCATION = Bygone.id("hauntings");

    public static boolean canSpawnInHauntings(EntityType<?> type) {
        if (type.getCategory() == HAUNTING_MOB_CATEGORY) return true;
        if (type.getCategory() != MobCategory.MONSTER) return false;
        return type == BGEntityTypes.WRAITH.get() || type == BGEntityTypes.GEIST.get() || type == BGEntityTypes.WALLOW.get();
    }

    public static MobCategory getSpawnCategory(Entity entity, MobCategory category) {
        if (category == MobCategory.MONSTER && entity instanceof LivingEntity living
            && canSpawnInHauntings(living.getType()) && living.bygone$getHauntingsFadeTicks() >= 0) return HAUNTING_MOB_CATEGORY;
        return category;
    }

    public static boolean checkHauntingsActive(Level level) {
        if (!(level instanceof ServerLevel serverLevel)) return false;

        BygoneWeather weather = BygoneWeather.getOrDefault(serverLevel);
        if (weather == null) return false;

        return weather.getWeatherType(HAUNTINGS_LOCATION)
            .map(WeatherType::isActive).orElse(false);
    }
}
