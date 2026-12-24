package com.juniperdev.bygone.core.mixin;

import com.juniperdev.bygone.common.weather.weather_types.HauntingsCategoryHolder;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Mob.class)
public class MobMixin {
    @ModifyExpressionValue(
        method = "checkDespawn",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/EntityType;getCategory()Lnet/minecraft/world/entity/MobCategory;")
    )
    private MobCategory bygone$hauntingsDespawnRange(MobCategory category) {
        return HauntingsCategoryHolder.getSpawnCategory((Mob) (Object) this, category);
    }
}
