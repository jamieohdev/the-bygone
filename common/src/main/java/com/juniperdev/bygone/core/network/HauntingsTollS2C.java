package com.juniperdev.bygone.core.network;

import com.juniperdev.bygone.Bygone;
import com.juniperdev.bygone.client.ClientPacketHandler;
import com.juniperdev.bygone.common.weather.BygoneWeather;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record HauntingsTollS2C() implements S2CModPacket<RegistryFriendlyByteBuf> {
    public static final CustomPacketPayload.Type<HauntingsTollS2C> PACkET_ID = new CustomPacketPayload.Type<>(Bygone.id("hauntings_toll"));
    public static final StreamCodec<RegistryFriendlyByteBuf, HauntingsTollS2C> CODEC = StreamCodec.unit(new HauntingsTollS2C());

    @Override
    public void handleClient() { ClientPacketHandler.handle(this); }

    @Override
    public Type<? extends CustomPacketPayload> type() { return PACkET_ID; }
}

