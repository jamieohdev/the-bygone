package com.juniperdev.bygone.common.util;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;

public interface Animatable<T extends Entity & Animatable<T, S>, S extends Animatable.State<T>> {
    Holder<T, S> animations();
    EntityDataAccessor<Integer> getStateData();
    SynchedEntityData getAnimationEntityData();

    default S getState() {
        int index = this.getAnimationEntityData().get(this.getStateData());
        S[] values = this.animations().values;
        return values[index >= 0 && index < values.length ? index : 0];
    }

    default void setState(S state) {
        this.getAnimationEntityData().set(this.getStateData(), state.ordinal());
    }

    interface State<T extends Entity & Animatable<T, ?>> {
        int ordinal();

        default AnimationState get(T entity) {
            return entity.animations().states[this.ordinal()];
        }
    }

    class Holder<T extends Entity & Animatable<T, S>, S extends State<T>> {
        private final T parent;
        private final S[] values;
        private final AnimationState[] states;

        public Holder(T parent, S[] values) {
            this.parent = parent;
            this.values = values;
            if (this.values.length == 0) throw new IllegalStateException("At least one animation state is required");

            this.states = new AnimationState[this.values.length];
            for (int i = 0; i < this.values.length; i++) this.states[i] = new AnimationState();
            if (this.parent.level().isClientSide) this.states[0].start(this.parent.tickCount);
        }

        public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
            if (!this.parent.level().isClientSide || !this.parent.getStateData().equals(key)) return;

            S current = this.parent.getState();
            for (S state : this.values) {
                AnimationState animation = state.get(this.parent);
                if (state == current) animation.startIfStopped(this.parent.tickCount);
                else animation.stop();
            }
        }
    }
}
