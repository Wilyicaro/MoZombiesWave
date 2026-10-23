package wily.mozombieswave.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class DiscoZombie extends AbstractMoZombie {
    public DiscoZombie(EntityType<? extends AbstractMoZombie> entityType, Level world) {
        super(entityType, world);

    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.FOLLOW_RANGE, 45.0D).add(Attributes.MOVEMENT_SPEED, 0.35F).add(Attributes.ATTACK_DAMAGE, 3.0D).add(Attributes.SPAWN_REINFORCEMENTS_CHANCE, 1.0f).add(Attributes.MAX_HEALTH, 25D);
    }

    @Override
    protected void randomizeReinforcementsChance() {
        this.getAttribute(Attributes.SPAWN_REINFORCEMENTS_CHANCE).setBaseValue(1.0f);
    }

    @Override
    public SoundEvent getAmbientSound() {
        return SoundEvents.MUSIC_DISC_STAL/*? if >=1.20.5 {*//*.value()*//*?}*/;
    }

    @Override
    public int getAmbientSoundInterval() {
        return 1000 + random.nextInt(10) * 100;
    }

    @Override
    protected float getSoundVolume() {
        return 0.4F + random.nextFloat() / 4;
    }

    public void tick() {
        super.tick();

        if (!level().isClientSide()) return;

        double d0 = (getX() + random.nextFloat());
        double d1 = (getY() + random.nextFloat());
        double d2 = (getZ() + random.nextFloat());
        double d3 = (random.nextFloat() - 0.5D) * 0.25D;
        double d4 = (random.nextFloat() - 0.5D) * 0.25D;
        double d5 = (random.nextFloat() - 0.5D) * 0.25D;
        level().addParticle(ParticleTypes.NOTE, d0, d1, d2, d3, d4, d5);
    }

}

