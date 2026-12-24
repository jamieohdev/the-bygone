package com.juniperdev.bygone.common.item;

import com.juniperdev.bygone.common.component.item.WarHornData;
import com.juniperdev.bygone.core.registry.BGDataComponentTypes;
import com.juniperdev.bygone.core.registry.BGItems;
import com.juniperdev.bygone.core.registry.BGSoundEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;

import java.util.*;

public class MaliciousWarHornItem extends Item {
    private static final int MAX_VEXES = 5;
    private static final int RECHARGE_TIME_SECONDS = 100;
    private static final int VEX_LIFETIME_SECONDS = 40;
    private static final int DEATH_PENALTY_SECONDS = 20;
    private static final int USE_DURATION = 10;

    public MaliciousWarHornItem(Properties properties) {
        super(properties);
    }

    private static WarHornData getHornData(ItemStack stack) {
        return stack.getOrDefault(BGDataComponentTypes.WAR_HORN.get(), WarHornData.EMPTY);
    }

    private static void syncCooldown(Player player) {
        int cooldownSeconds = 0;
        for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) {
            ItemStack stack = player.getInventory().getItem(slot);
            if (stack.getItem() instanceof MaliciousWarHornItem) {
                cooldownSeconds = Math.max(cooldownSeconds, getHornData(stack).cooldownSeconds());
            }
        }
        if (cooldownSeconds > 0) {
            player.getCooldowns().addCooldown(BGItems.MALICIOUS_WAR_HORN.get(), cooldownSeconds * 20);
        }
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemStack = player.getItemInHand(hand);

        WarHornData data = getHornData(itemStack);
        if (data.cooldownSeconds() > 0 || player.getCooldowns().isOnCooldown(this)) {
            if (!level.isClientSide) {
                player.displayClientMessage(
                        Component.translatable("item.bygone.malicious_war_horn.cooldown", data.cooldownSeconds())
                                .withStyle(ChatFormatting.RED),
                        true
                );
            }
            return InteractionResultHolder.fail(itemStack);
        }
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(itemStack);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity user) {
        if (level instanceof ServerLevel serverLevel && user instanceof Player player) {
            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    BGSoundEvents.WAR_HORN_USE.get(), SoundSource.RECORDS, 1.5F, 1.0F);
            level.gameEvent(GameEvent.INSTRUMENT_PLAY, player.position(), GameEvent.Context.of(player));

            this.spawnHornParticles(serverLevel, player);
            stack.set(BGDataComponentTypes.WAR_HORN.get(), this.releaseVexes(serverLevel, player));

            player.awardStat(Stats.ITEM_USED.get(this));
            syncCooldown(player);
        }

        return stack;
    }

    private WarHornData releaseVexes(ServerLevel serverLevel, Player player) {
        List<UUID> vexIds = new ArrayList<>(MAX_VEXES);

        for (int i = 0; i < MAX_VEXES; i++) {
            double angle = (2 * Math.PI / MAX_VEXES) * i;
            double x = player.getX() + Math.cos(angle) * 2;
            double z = player.getZ() + Math.sin(angle) * 2;
            double y = player.getY() + 1;

            Vex vex = EntityType.VEX.create(serverLevel);
            if (vex != null) {
                vex.moveTo(x, y, z, player.getYRot(), 0.0F);
                vex.setBoundOrigin(player.blockPosition());
                vex.setLimitedLife(VEX_LIFETIME_SECONDS * 20);
                vex.setPersistenceRequired();

                serverLevel.addFreshEntity(vex);
                vexIds.add(vex.getUUID());
            }
        }

        return new WarHornData(vexIds, RECHARGE_TIME_SECONDS, VEX_LIFETIME_SECONDS);
    }

    public static void onVexDeath(Vex vex, ServerLevel level) {
        for (ServerPlayer player : level.getServer().getPlayerList().getPlayers()) {
            for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) {
                ItemStack hornStack = player.getInventory().getItem(slot);
                if (!(hornStack.getItem() instanceof MaliciousWarHornItem)) {
                    continue;
                }

                WarHornData data = getHornData(hornStack);
                if (!data.activeVexes().contains(vex.getUUID())) {
                    continue;
                }

                List<UUID> newVexes = new ArrayList<>(data.activeVexes());
                newVexes.remove(vex.getUUID());

                int cooldown = data.cooldownSeconds() + DEATH_PENALTY_SECONDS;
                hornStack.set(BGDataComponentTypes.WAR_HORN.get(), new WarHornData(newVexes, cooldown, data.vexTimeLeft()));
                syncCooldown(player);
                return;
            }
        }
    }

    private void spawnHornParticles(ServerLevel level, Player player) {
        Vec3 lookDirection = player.getLookAngle();
        double hornX = player.getX() + lookDirection.x * 0.5;
        double hornY = player.getY() + player.getEyeHeight() - 0.2;
        double hornZ = player.getZ() + lookDirection.z * 0.5;

        for (int i = 0; i < 100; i++) {
            double angle = 2 * Math.PI * level.random.nextDouble();
            double radius = level.random.nextDouble() * 3.0;
            double height = (level.random.nextDouble() - 0.5) * 2.0;

            double offsetX = Math.cos(angle) * radius * 0.3;
            double offsetY = height * 0.3;
            double offsetZ = Math.sin(angle) * radius * 0.3;

            level.sendParticles(ParticleTypes.SOUL,
                    hornX, hornY, hornZ,
                    1, offsetX, offsetY, offsetZ, 0.1);
        }
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (!(level instanceof ServerLevel serverLevel) || !(entity instanceof Player player) || level.getGameTime() % 20 != 0) return;

        WarHornData data = getHornData(stack);
        List<UUID> activeVexes = data.activeVexes();
        if (data.cooldownSeconds() == 0 && data.vexTimeLeft() == 0 && activeVexes.isEmpty()) return;

        int cooldown = Math.max(0, data.cooldownSeconds() - 1);
        int vexTime = Math.max(0, data.vexTimeLeft() - 1);
        if (vexTime == 0 && !activeVexes.isEmpty()) {
            for (UUID vexId : activeVexes) {
                if (serverLevel.getEntity(vexId) instanceof Vex vex) {
                    vex.discard();
                }
            }
            activeVexes = List.of();
        }
        stack.set(BGDataComponentTypes.WAR_HORN.get(), new WarHornData(activeVexes, cooldown, vexTime));
        if (cooldown > 0 && !player.getCooldowns().isOnCooldown(this)) {
            syncCooldown(player);
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);

        tooltipComponents.add(Component.translatable("item.bygone.malicious_war_horn.desc1")
                .withStyle(ChatFormatting.GRAY));
        tooltipComponents.add(Component.translatable("item.bygone.malicious_war_horn.desc2")
                .withStyle(ChatFormatting.GRAY));

        WarHornData data = getHornData(stack);

        if (!data.activeVexes().isEmpty()) {
            tooltipComponents.add(Component.translatable("item.bygone.malicious_war_horn.vexes_active", data.activeVexes().size())
                    .withStyle(ChatFormatting.AQUA));
        }

        if (data.cooldownSeconds() > 0) {
            tooltipComponents.add(Component.translatable("item.bygone.malicious_war_horn.cooldown_remaining", data.cooldownSeconds())
                    .withStyle(ChatFormatting.RED));
        } else {
            tooltipComponents.add(Component.translatable("item.bygone.malicious_war_horn.ready")
                    .withStyle(ChatFormatting.GREEN));
        }
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return USE_DURATION;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.TOOT_HORN;
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return !getHornData(stack).activeVexes().isEmpty();
    }
}
