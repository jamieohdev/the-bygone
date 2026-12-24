package com.juniperdev.bygone.common.weather.weather_types;

import com.juniperdev.bygone.core.network.HauntingsTollS2C;
import com.juniperdev.bygone.core.network.PacketHandler;
import com.juniperdev.bygone.core.registry.BGCriteria;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class HauntingsEvent extends WeatherType {
    public static final String TIME = "time";
    private static final String ENABLED = "enabled";
    public static final int HAUNTING_DURATION = 12000;
    public static final int HAUNTING_CYCLE = HAUNTING_DURATION * 5;
    public static final int TOTAL_CYCLE = HAUNTING_CYCLE + HAUNTING_DURATION;
    public static final int DESPAWN_TICKS = 100;

    private final List<ServerPlayer> playerList = new ArrayList<>();

    public HauntingsEvent(ResourceLocation id, @Nullable ServerLevel level) {
        super(id, level);
        this.registerProperty(WeatherProperties::ofInt, TIME, 0).setSync(false);
        this.registerProperty(WeatherProperties::ofBool, ENABLED, false);
    }

    @Override
    public float fogModifier() {
        return this.isActive() ? 2f : 0f;
    }

    private boolean canSurviveHauntings(ServerPlayer player) {
        return player.isAlive() && !player.isSpectator() && player.level() == this.level && !player.hasDisconnected();
    }

    @Override
    public void tick() {
        assert this.level != null;

        WeatherProperties.WeatherProperty<Integer> time = this.getProperty(TIME);
        int nextTime = (time.getValue() + 1) % TOTAL_CYCLE;
        boolean wasActive = this.isActive();
        boolean active = nextTime > HAUNTING_CYCLE;
        time.setValue(nextTime);
        this.getProperty(ENABLED).setValue(active);
        time.setSync(nextTime % 20 == 0 || wasActive != active);

        if (wasActive) {
            this.playerList.removeIf(player -> !this.canSurviveHauntings(player));
        }
        if (!wasActive && active) {
            this.playerList.clear();
            for (ServerPlayer player : this.level.players()) {
                if (this.canSurviveHauntings(player)) this.playerList.add(player);
            }
            PacketHandler.sendPacketToAllInLevel(this.level, new HauntingsTollS2C());
        } else if (wasActive && !active) {
            if (nextTime == 0) {
                for (ServerPlayer player : this.playerList) {
                    BGCriteria.SURVIVE_HAUNTINGS_CRITERION.trigger(player);
                }
            }
            this.playerList.clear();
        }
        super.tick();
    }

    @Override
    public boolean isActive() {
        return this.<Boolean>getProperty(ENABLED).getValue();
    }

    @Override
    public void startWeather() {
        this.getProperty(TIME).setValue(HAUNTING_CYCLE);
    }

    @Override
    public void clearWeather() {
        this.getProperty(TIME).setValue(0);
    }
}
