package wily.mozombieswave.entity;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.monster.Witch;
import net.minecraft.world.entity.projectile.Projectile;
//? if <=1.21.1 {
import net.minecraft.world.entity.projectile.ThrownPotion;
//?} else if <=1.21.10 {
/*import net.minecraft.world.entity.projectile.ThrownSplashPotion;
*///?} else {
/*import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownSplashPotion;
*///?}
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
//? if >=1.20.5 {
/*import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
*///?} else {
import net.minecraft.world.item.alchemy.PotionUtils;
//?}
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class ZombieAlchemist extends AbstractMoZombie implements RangedAttackMob {
    private static final EntityDataAccessor<Boolean> DATA_USING_ITEM = SynchedEntityData.defineId(ZombieAlchemist.class, EntityDataSerializers.BOOLEAN);
    private int usingTime;

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes().add(Attributes.FOLLOW_RANGE, 60.0D).add(Attributes.MOVEMENT_SPEED, 0.4F).add(Attributes.ATTACK_DAMAGE, 3.0D).add(Attributes.SPAWN_REINFORCEMENTS_CHANCE).add(Attributes.MAX_HEALTH, 25D);
    }

    public ZombieAlchemist(EntityType<ZombieAlchemist> entityType, Level world) {
        super(entityType, world);
    }

    @Override
    protected void addBehaviourGoals() {
        super.addBehaviourGoals();
        if (this.random.nextFloat() <= 0.6f)
            this.goalSelector.addGoal(2, new RangedAttackGoal(this, 1.0, 60, 10.0F));
    }

    //? if <1.20.5 {
    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_USING_ITEM, false);
    }
    //?} else {
    /*@Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_USING_ITEM, false);
    }
    *///?}

    public void setUsingItem(boolean p_34164_) {
        this.getEntityData().set(DATA_USING_ITEM, p_34164_);
    }

    public boolean isDrinkingPotion() {
        return this.getEntityData().get(DATA_USING_ITEM);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (this.isDrinkingPotion()) {
            if (this.usingTime-- <= 0) {
                this.setUsingItem(false);
                ItemStack itemstack = this.getMainHandItem();
                this.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
                //? if >=1.20.5 {
                /*PotionContents potioncontents = itemstack.get(DataComponents.POTION_CONTENTS);
                if (itemstack.is(Items.POTION) && potioncontents != null) {
                    potioncontents.forEachEffect(this::addEffect/^? if >=1.21.2 {^//^, itemstack.getOrDefault(DataComponents.POTION_DURATION_SCALE, 1.0F)^//^?}^/);
                }
                *///?} else {
                List<MobEffectInstance> list;
                if (itemstack.is(Items.POTION) && (list = PotionUtils.getMobEffects(itemstack)) != null) {
                    for (MobEffectInstance mobEffectInstance : list) {
                        this.addEffect(new MobEffectInstance(mobEffectInstance));
                    }
                }
                //?}

                this.gameEvent(GameEvent.DRINK);
            }
        } else {
            /*? if <1.20.5 {*/Potion/*?} else {*//*Holder<Potion>*//*?}*/ potion = null;
            if (this.random.nextFloat() < 0.15F && this.isEyeInFluid(FluidTags.WATER) && !this.hasEffect(MobEffects.WATER_BREATHING)) {
                potion = Potions.WATER_BREATHING;
            } else if ((this.random.nextFloat() < 0.15F || level()./*? if >=1.21.5 {*//*isBrightOutside()*//*?} else {*/isDay()/*?}*/)
                    && (this.isOnFire() || this.getLastDamageSource() != null && this.getLastDamageSource().is(DamageTypeTags.IS_FIRE))
                    && !this.hasEffect(MobEffects.FIRE_RESISTANCE)) {
                potion = Potions.FIRE_RESISTANCE;
            } else if (this.random.nextFloat() < 0.05F && this.getHealth() < this.getMaxHealth()) {
                potion = Potions.STRONG_HARMING;
            } else if (this.random.nextFloat() < 0.5F
                    && this.getTarget() != null
                    && !this.hasEffect(MobEffects./*? if >1.21.1 {*//*SPEED*//*?} else {*/MOVEMENT_SPEED/*?}*/)
                    && this.getTarget().distanceToSqr(this) > 121.0) {
                potion = Potions.SWIFTNESS;
            }

            if (potion != null) {
                //? if <1.20.5 {
                this.setItemSlot(EquipmentSlot.MAINHAND, PotionUtils.setPotion(new ItemStack(Items.POTION), potion));
                this.usingTime = this.getMainHandItem().getUseDuration();
                //?} else {
                /*this.setItemSlot(EquipmentSlot.MAINHAND, PotionContents.createItemStack(Items.POTION, potion));
                this.usingTime = this.getMainHandItem().getUseDuration(this);
                *///?}
                this.setUsingItem(true);
                if (!this.isSilent()) {
                    this.level()
                            .playSound(
                                    null,
                                    this.getX(),
                                    this.getY(),
                                    this.getZ(),
                                    SoundEvents.GENERIC_DRINK,
                                    this.getSoundSource(),
                                    1.0F,
                                    0.8F + this.random.nextFloat() * 0.4F
                            );
                }
            }
        }
    }

    @Override
    public void performRangedAttack(LivingEntity livingEntity, float dmg) {
        if (this.isDrinkingPotion()) return;

        Vec3 vec3 = livingEntity.getDeltaMovement();
        double d0 = livingEntity.getX() + vec3.x - this.getX();
        double d1 = livingEntity.getEyeY() - 1.1F - this.getY();
        double d2 = livingEntity.getZ() + vec3.z - this.getZ();
        double d3 = Math.sqrt(d0 * d0 + d2 * d2);
        boolean isInverted = livingEntity.isInvertedHealAndHarm();
        /*? if <1.20.5 {*/Potion/*?} else {*//*Holder<Potion>*//*?}*/ potion = isInverted ? Potions.STRONG_HEALING : Potions.STRONG_HARMING;
        if (d3 >= 6.0 && !livingEntity.hasEffect(MobEffects./*? if >1.21.1 {*//*SLOWNESS*//*?} else {*/MOVEMENT_SLOWDOWN/*?}*/)) {
            potion = Potions.TURTLE_MASTER;
        } else if (livingEntity.getHealth() >= 8.0F && !livingEntity.hasEffect(MobEffects.POISON) && !isInverted) {
            potion = Potions.POISON;
        } else if (d3 <= 3.0 && !livingEntity.hasEffect(MobEffects.WEAKNESS) && this.random.nextFloat() < 0.25F) {
            potion = Potions.WEAKNESS;
        }

        if (this.level() instanceof ServerLevel serverlevel) {
            //? if >=1.20.5 {
            /*ItemStack itemstack = PotionContents.createItemStack(Items.SPLASH_POTION, potion);
            *///?} else {
            ItemStack itemstack = PotionUtils.setPotion(new ItemStack(Items.SPLASH_POTION), potion);
            //?}
            //? if <=1.21.1 {
            ThrownPotion thrownPotion = new ThrownPotion(serverlevel, this);
            thrownPotion.setItem(itemstack);
            thrownPotion.setXRot(thrownPotion.getXRot() - -20.0f);
            thrownPotion.shoot(d0, d1 + d3 * 0.2, d2, 0.75f, 8.0f);
            this.level().addFreshEntity(thrownPotion);
            //?} else {
            /*Projectile.spawnProjectileUsingShoot(ThrownSplashPotion::new, serverlevel, itemstack, this, d0, d1 + d3 * 0.2, d2, 0.75F, 8.0F);
            *///?}
        }

        if (!this.isSilent()) {
            this.level()
                    .playSound(
                            null,
                            this.getX(),
                            this.getY(),
                            this.getZ(),
                            SoundEvents.LINGERING_POTION_THROW,
                            this.getSoundSource(),
                            1.0F,
                            0.8F + this.random.nextFloat() * 0.4F
                    );
        }
    }

}
