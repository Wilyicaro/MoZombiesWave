package wily.mozombieswave.mixin.base;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Giant;
import net.minecraft.world.entity.monster.Monster;
//? if <=1.21.10 {
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.animal.Turtle;
import net.minecraft.world.entity.monster.ZombifiedPiglin;
import net.minecraft.world.entity.npc.AbstractVillager;
//?} else {
/*import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.turtle.Turtle;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
*///?}
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import wily.mozombieswave.entity.Survivor;
import wily.mozombieswave.entity.ZombieNotch;

@Mixin(Giant.class)
public class GiantMixin extends Monster {
    protected GiantMixin(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 8.0F));
        goalSelector.addGoal(1, new RandomLookAroundGoal(this));
        goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0D, false));
        goalSelector.addGoal(6, new MoveThroughVillageGoal(this, 1.0D, true, 4, () -> true));
        goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        goalSelector.addGoal(1, (new HurtByTargetGoal(this)).setAlertOthers(ZombifiedPiglin.class));
        goalSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, ZombieNotch.class, true));
        goalSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        goalSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, AbstractVillager.class, true));
        goalSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
        goalSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Turtle.class, true));
        goalSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Survivor.class, true));
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ZOMBIE_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.ZOMBIE_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ZOMBIE_DEATH;
    }

    @Override
    public float getVoicePitch() {
        return super.getVoicePitch() / 2;
    }

    //Note: Fixes the Giant Natural Spawning
    @ModifyReturnValue(method = "getWalkTargetValue", at = @At("RETURN"))
    private float getWalkTargetValue(float original) {
        return -original;
    }
}
