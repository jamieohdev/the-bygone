package com.juniperdev.bygone.core.registry;

import com.juniperdev.bygone.Bygone;
// please use these packages for any records you wanna attach. see BGDataComponentTypes for examples
// import com.juniperdev.bygone.common.component.block.*;
import com.juniperdev.bygone.common.component.entity.*;
// import com.juniperdev.bygone.common.component.chunk.*;
import com.juniperdev.bygone.core.platform.InterAttachmentType;

import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.entity.player.Player;

public class BGAttachmentTypes{
    public static final InterAttachmentType<Integer> LAST_TICK_IN_PORTAL =
            new InterAttachmentType.Builder(Bygone.id("last_tick_in_portal")).withDefault(0).build();
    public static final InterAttachmentType<HookData> HOOK =
            new InterAttachmentType.Builder(Bygone.id("hook")).syncWith(HookData.STREAM_CODEC).build();



    public static void init(){}
}
