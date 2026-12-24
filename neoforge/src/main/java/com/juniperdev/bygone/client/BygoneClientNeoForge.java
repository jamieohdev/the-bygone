package com.juniperdev.bygone.client;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.BygoneNeoForge;
import com.juniperdev.bygone.client.particles.ArcaneSymbolParticle;
import com.juniperdev.bygone.client.particles.BlemishParticle;
import com.juniperdev.bygone.client.particles.UpsidedownDropParticle;
import com.juniperdev.bygone.client.renderer.effect.FogEffectRenderer;
import com.juniperdev.bygone.client.renderer.entity.AmphoraBlockEntityRenderer;
import com.juniperdev.bygone.client.screen.PortalOverlay;
import com.juniperdev.bygone.common.block.JamiesModWoodType;
import com.juniperdev.bygone.common.item.HauntingTimeProperty;
import com.juniperdev.bygone.core.registry.BGBlockEntities;
import com.juniperdev.bygone.core.registry.BGItems;
import com.juniperdev.bygone.core.registry.BGParticleTypes;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.event.RegisterShadersEvent;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

import java.io.IOException;

public class BygoneClientNeoForge {

    public static void init(IEventBus eventBus) {
        eventBus.addListener(BygoneClientNeoForge::setup);
        eventBus.addListener(BygoneClientNeoForge::fluidRegister);
        eventBus.addListener(BygoneClientNeoForge::createRenderers);
        eventBus.addListener(BygoneClientNeoForge::registerShaders);
        eventBus.addListener(BygoneClientNeoForge::createModelLayers);
        eventBus.addListener(BygoneClientNeoForge::registerParticleFactories);
        eventBus.addListener(BygoneClientNeoForge::renderGui);
    }

    public static void fluidRegister(final RegisterClientExtensionsEvent event) {
        event.registerFluidType(new LithoClientExtensions(), BygoneNeoForge.LITHO_TYPE.get());
    }

    static void setup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            BygoneClient.registerRenderLayers(ItemBlockRenderTypes::setRenderLayer);
            BygoneClient.registerModelPredicateProviders();
            Sheets.addWoodType(JamiesModWoodType.ANCIENT);
            ItemProperties.register(BGItems.HAUNTING_CLOCK.get(), Bygone.id("haunting_time"), new HauntingTimeProperty());
        });
    }

    static void registerShaders(final RegisterShadersEvent event) {
        try {
            ShaderInstance shaderInstance = new ShaderInstance(
                event.getResourceProvider(),
                FogEffectRenderer.FOG_SHADER,
                DefaultVertexFormat.POSITION
            );
            FogEffectRenderer.getInstance()
                .accept(shaderInstance);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void createRenderers(EntityRenderersEvent.RegisterRenderers event) {
        BygoneClient.createEntityRenderers(event::registerEntityRenderer);
        event.registerBlockEntityRenderer(BGBlockEntities.AMPHORA.get(), AmphoraBlockEntityRenderer::new);
    }


    static void createModelLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        BygoneClient.createModelLayers(event::registerLayerDefinition);
    }

    static void registerParticleFactories(RegisterParticleProvidersEvent event) {
        BygoneClient.registerParticleFactories(event::registerSpriteSet);
        event.registerSpriteSet(BGParticleTypes.BLEMISH, BlemishParticle.BlemishBlockProvider::new);
        event.registerSpriteSet(BGParticleTypes.ARCANE_SYMBOL, ArcaneSymbolParticle.Provider::new);
        event.registerSpriteSet(BGParticleTypes.UPSIDEDOWN, UpsidedownDropParticle.Provider::new);

    }


    public static void renderGui(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.CAMERA_OVERLAYS, ResourceLocation.fromNamespaceAndPath(Bygone.MOD_ID, "portal_overlay"), new PortalOverlay());
   }
}
