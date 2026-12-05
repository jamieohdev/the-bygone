package com.juniperdev.bygone.common.entity.ai;

import com.juniperdev.bygone.core.init.JamiesModTag;
import net.minecraft.world.item.ItemStack;

public class SewerBrain {

    protected static boolean isCopperOrVerdigris(ItemStack stack) {
        return stack.is(JamiesModTag.VERDAGRIS_ITEMS) || stack.is(JamiesModTag.COPPER_BLOCKS);
    }
}
