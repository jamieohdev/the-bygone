package com.juniperdev.bygone.client.particles;

import com.juniperdev.bygone.core.registry.BGBlocks;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.Mth;

public class WormParticle extends TextureSheetParticle {
    private final SpriteSet sprites;
    private final boolean inSoil;

    WormParticle(ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteSet spriteProvider) {
        super(world, x, y, z, 0, 0, 0);
        this.sprites = spriteProvider;
        BlockPos pos = BlockPos.containing(x, y, z);
        this.inSoil = world.getBlockState(pos.below()).is(BGBlocks.WRIGGLING_SOIL.get()) && !world.isWaterAt(pos);
        this.setSize(0.02F, 0.02F);
        this.pickSprite(spriteProvider);
        this.quadSize = 0.1F + this.random.nextFloat() * 0.05F;
        this.lifetime = this.inSoil ? 18 : 40 + this.random.nextInt(20);
        this.gravity = -0.04F;

        this.xd = velocityX;
        this.yd = velocityY;
        this.zd = velocityZ;
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;

        if (this.inSoil) {
            BlockPos soil = BlockPos.containing(this.x, this.y, this.z).below();
            if (++this.age >= this.lifetime || !this.level.getBlockState(soil).is(BGBlocks.WRIGGLING_SOIL.get())
                    || !this.level.isEmptyBlock(soil.above())) {
                this.remove();
                return;
            }
            this.setSpriteFromAge(this.sprites);
            float progress = (float) this.age / this.lifetime;
            this.setPos(this.x, soil.getY() + 1.01 + 0.12 * Mth.sin(progress * Mth.PI), this.z);
            this.oRoll = this.roll;
            this.roll = Mth.sin(progress * Mth.TWO_PI * 2.0F) * 0.4F;
            return;
        }

        if (this.lifetime-- <= 0) {
            this.remove();
            return;
        }

        BlockPos pos = BlockPos.containing(this.x, this.y, this.z);
        if (this.level.isWaterAt(pos)) {
            this.yd = 0.04F;
        } else if (this.level.isWaterAt(pos.below())) {
            this.yd *= this.yd < 0 ? -0.6F : 0.8F;
        } else {
            this.remove();
            return;
        }

        this.yd -= this.gravity;
        this.move(this.xd, this.yd, this.zd);
        this.xd *= 0.98F;
        this.zd *= 0.98F;
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
    }

    public static class Factory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteProvider;

        public Factory(SpriteSet spriteProvider) {
            this.spriteProvider = spriteProvider;
        }

        @Override
        public Particle createParticle(SimpleParticleType type, ClientLevel world, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
            return new WormParticle(world, x, y, z, velocityX, velocityY, velocityZ, this.spriteProvider);
        }
    }
}
