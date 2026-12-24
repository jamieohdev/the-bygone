package com.juniperdev.bygone.core.mixin;

import com.juniperdev.bygone.common.weather.weather_types.HauntingsCategoryHolder;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.NaturalSpawner;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(NaturalSpawner.SpawnState.class)
public class SpawnStateMixin {
    @ModifyExpressionValue(
        method = "afterSpawn",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/EntityType;getCategory()Lnet/minecraft/world/entity/MobCategory;")
    )
    private MobCategory bygone$countHauntingsMob(MobCategory category, Mob mob) {
        return HauntingsCategoryHolder.getSpawnCategory(mob, category);
    }
}
