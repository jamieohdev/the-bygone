package com.juniperdev.bygone.core.registry;

import com.juniperdev.bygone.common.block.DoguBlock;
import net.minecraft.world.level.block.state.properties.EnumProperty;

public class BGBlockProperties {
    public static final EnumProperty<DoguBlock.Pose> DOGU_POSE = EnumProperty.create("dogu_pose", DoguBlock.Pose.class);

    public static void init() {

    }

}
