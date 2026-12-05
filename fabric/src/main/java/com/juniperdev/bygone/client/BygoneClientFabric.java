package com.juniperdev.bygone.client;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.client.fluids.BGFluidRenderer;
import com.juniperdev.bygone.client.renderer.effect.FogEffectRenderer;
import com.juniperdev.bygone.client.renderer.entity.AmphoraBlockEntityRenderer;
import com.juniperdev.bygone.client.renderer.entity.BygoneDimensionEffects;
import com.juniperdev.bygone.client.screen.PortalOverlay;
import com.juniperdev.bygone.common.block.JamiesModWoodType;
import com.juniperdev.bygone.common.item.HauntingTimeProperty;
import com.juniperdev.bygone.common.item.VerdigrisBladeItem;
import com.juniperdev.bygone.common.weather.BygoneWeather;
import com.juniperdev.bygone.core.registry.BGBlockEntities;
import com.juniperdev.bygone.core.registry.BGDimensions;
import com.juniperdev.bygone.core.registry.BGItems;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.Objects;

public class BygoneClientFabric implements ClientModInitializer {
    public static ResourceLocation BYGONE = Bygone.id("bygone");

    public static boolean isBlockingOnViaVersion(LivingEntity entity) {
        Item item = entity.getMainHandItem().getItem() instanceof VerdigrisBladeItem ? entity.getMainHandItem().getItem() : entity.getOffhandItem().getItem();
        if (!(item instanceof VerdigrisBladeItem)) return false;
        item.components();
        return item.components().has(DataComponents.FOOD) && Objects.requireNonNull(item.components().get(DataComponents.FOOD)).eatSeconds() == 3600;
    }


    @Override
    public void onInitializeClient() {
        BGFluidRenderer.initialize();
        BygoneClient.registerRenderLayers(BlockRenderLayerMap.INSTANCE::putBlock);
        BygoneClient.createEntityRenderers(EntityRendererRegistry::register);
        BlockEntityRendererRegistry.register(BGBlockEntities.AMPHORA.get(), AmphoraBlockEntityRenderer::new);
        BygoneClient.createModelLayers((modelLayerLocation, layerDefinitionSupplier) -> EntityModelLayerRegistry.registerModelLayer(modelLayerLocation, layerDefinitionSupplier::get));
        BygoneClient.registerParticleFactories((particleType, spriteParticleRegistration) -> ParticleFactoryRegistry.getInstance().register(particleType, spriteParticleRegistration::create));

        PortalOverlay overlay = new PortalOverlay();
        HudRenderCallback.EVENT.register(overlay::render);

        DimensionRenderingRegistry.registerWeatherRenderer(BGDimensions.BYGONE_LEVEL_KEY,
        worldRenderContext -> {
            Level level = worldRenderContext.world();
            if (!level.dimension().equals(BGDimensions.BYGONE_LEVEL_KEY)) return;

            BygoneWeather.Client clientWeather = BygoneWeather.Client.getInstance();
            Vec3 cameraPosition = worldRenderContext.camera().getPosition();
            clientWeather.stream().forEach((renderer)
                    -> renderer.render(
                    level, worldRenderContext.lightmapTextureManager(),
                    worldRenderContext.camera().getPartialTickTime(),
                    cameraPosition.x, cameraPosition.y, cameraPosition.z
                )
            );
        });

        CoreShaderRegistrationCallback.EVENT.register(context ->
            context.register(
                FogEffectRenderer.FOG_SHADER,
                DefaultVertexFormat.POSITION,
                FogEffectRenderer.getInstance()::accept
            )
        );

        WorldRenderEvents.AFTER_TRANSLUCENT.register(context -> {
            // TODO store context for fabric. ough that feels like it should be in a library
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft.level == null || !minecraft.level.dimension()
                .equals(BGDimensions.BYGONE_LEVEL_KEY)) return;

            FogEffectRenderer fogRenderer = FogEffectRenderer.getInstance();
            fogRenderer.render(
                minecraft, context.projectionMatrix(), context.camera(),
                context.tickCounter().getGameTimeDeltaPartialTick(false)
            );
            minecraft.getMainRenderTarget().bindWrite(true);
//            }
        });

        DimensionRenderingRegistry.registerDimensionEffects(BYGONE, BygoneDimensionEffects.INSTANCE);
//        DimensionRenderingRegistry.registerSkyRenderer(BGDimensions.BYGONE_LEVEL_KEY, BygoneSkyRenderer.INSTANCE);

        BygoneClient.registerModelPredicateProviders();

        Sheets.SIGN_MATERIALS.put(JamiesModWoodType.ANCIENT, Sheets.getSignMaterial(JamiesModWoodType.ANCIENT));
        Sheets.HANGING_SIGN_MATERIALS.put(JamiesModWoodType.ANCIENT, Sheets.getHangingSignMaterial(JamiesModWoodType.ANCIENT));

        ItemProperties.register(
            BGItems.HAUNTING_CLOCK.get(),
            Bygone.id("haunting_time"),
            new HauntingTimeProperty()
        );

        //   BlockEntityRendererFactories.register(JamiesModBlockEntities.BRUSHABLE_BLOCK, BygoneBrushableBlockEntityRenderer::new);
    }
}
