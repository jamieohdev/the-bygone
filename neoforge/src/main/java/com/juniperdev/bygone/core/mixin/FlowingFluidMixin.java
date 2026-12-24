package com.juniperdev.bygone.core.mixin;

import com.juniperdev.bygone.BygoneNeoForge;
import com.juniperdev.bygone.common.block.fluids.LithoFluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(LithoFluid.class)
public abstract class FlowingFluidMixin extends FlowingFluid
{
    @Override
    public @NotNull FluidType getFluidType()
    {
        return BygoneNeoForge.LITHO_TYPE.get();
    }
}
