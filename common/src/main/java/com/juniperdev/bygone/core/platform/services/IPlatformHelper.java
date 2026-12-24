package com.juniperdev.bygone.core.platform.services;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.core.network.C2SModPacket;
import com.juniperdev.bygone.core.network.S2CModPacket;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

public interface IPlatformHelper {
    String getPlatformName();

    boolean isModLoaded(String modId);

    boolean isDevelopmentEnvironment();

    default String getEnvironmentName() {
        return isDevelopmentEnvironment() ? "development" : "production";
    }

    default <T extends Entity> EntityType<T> buildEntityType(String name, EntityType.Builder<T> builder) {
        return builder.build(Bygone.id(name).toString());
    }

    <MSG extends S2CModPacket<?>> void registerClientPlayPacket(CustomPacketPayload.Type<MSG> type, StreamCodec<RegistryFriendlyByteBuf, MSG> streamCodec);

    <MSG extends C2SModPacket<?>> void registerServerPlayPacket(CustomPacketPayload.Type<MSG> type, StreamCodec<RegistryFriendlyByteBuf, MSG> streamCodec);

    void sendToClient(S2CModPacket<?> msg, ServerPlayer player);

    void sendToServer(C2SModPacket<?> msg);

    void sendToTracking(S2CModPacket<?> msg, Entity entity, boolean includeSelf);

    int getTimeInBygone(Entity entity);

    void setTimeInBygone(Entity entity, int time);
}
