package wily.mozombieswave.entity;

//? if >=1.20.5 {
/*import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import net.minecraft.core.component.DataComponents;
*///?}
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.Difficulty;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
//? if <=1.21.10 {
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Zombie;
//?} else {
/*import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.monster.zombie.Zombie;
*///?}
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
//? if >=1.21.10 {
/*import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
*///?}
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;
import wily.factoryapi.util.CompoundTagUtil;
import wily.mozombieswave.init.MoZombiesRegistries;

import java.util.List;
import java.util.UUID;
import java.util.function.IntFunction;


public class Survivor extends AgeableMob implements NeutralMob {
    private static final EntityDataAccessor<Integer> DATA_VARIANT_ID = SynchedEntityData.defineId(Survivor.class, EntityDataSerializers.INT);
    private static final UniformInt ALERT_INTERVAL = TimeUtil.rangeOfSeconds(4, 6);
    private static final UniformInt PERSISTENT_ANGER_TIME = TimeUtil.rangeOfSeconds(20, 39);
    private int ticksUntilNextAlert;
    //? if <=1.21.10 {
    private UUID persistentAngerTarget;
    private int remainingPersistentAngerTime;
    //?} else {
    /*private EntityReference<LivingEntity> persistentAngerTarget;
    private long persistentAngerEndTime;
    *///?}

    public Survivor(EntityType<Survivor> entityType, Level world) {
        super(entityType, world);

    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.FOLLOW_RANGE, 30.0D).add(Attributes.MOVEMENT_SPEED, 0.3D).add(Attributes.ATTACK_DAMAGE, 3D).add(Attributes.ARMOR, 0.0D).add(Attributes.SPAWN_REINFORCEMENTS_CHANCE).add(Attributes.MAX_HEALTH, 20D);
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel p_146743_, AgeableMob p_146744_) {
        Survivor survivor = new Survivor(MoZombiesRegistries.SURVIVOR.get(), p_146743_);
        survivor.finalizeSpawn(p_146743_, p_146743_.getCurrentDifficultyAt(survivor.blockPosition()), /*? if <1.21.5 {*/MobSpawnType.BREEDING/*?} else {*//*EntitySpawnReason.BREEDING*//*?}*/, null/*? if <1.20.5 {*/, null/*?}*/);
        return survivor;
    }

    //? if <1.20.5 {
    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_VARIANT_ID, Variant.DEFAULT.getId());
    }
    //?} else {
    /*@Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_VARIANT_ID, Variant.DEFAULT.getId());
    }

    *///?}

    @Override
    public boolean canPickUpLoot() {
        return true;
    }

    public Variant getVariant() {
        return Variant.BY_ID.apply(this.getEntityData().get(DATA_VARIANT_ID));
    }

    public void setVariant(Variant variant) {
        this.getEntityData().set(DATA_VARIANT_ID, variant.ordinal());
    }

    //? if <=1.21.10 {
    @Override
    public int getRemainingPersistentAngerTime() {
        return this.remainingPersistentAngerTime;
    }

    @Override
    public void setRemainingPersistentAngerTime(int p_230260_1_) {
        this.remainingPersistentAngerTime = p_230260_1_;
    }

    public void startPersistentAngerTimer() {
        this.setRemainingPersistentAngerTime(PERSISTENT_ANGER_TIME.sample(this.random));
    }

    @Nullable
    @Override
    public UUID getPersistentAngerTarget() {
        return this.persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable UUID p_230259_1_) {
        this.persistentAngerTarget = p_230259_1_;
    }

    //?} else {
    /*@Override
    public long getPersistentAngerEndTime() {
        return this.persistentAngerEndTime;
    }

    @Override
    public void setPersistentAngerEndTime(long time) {
        this.persistentAngerEndTime = time;
    }

    public void startPersistentAngerTimer() {
        this.setPersistentAngerEndTime(PERSISTENT_ANGER_TIME.sample(this.random));
    }

    @Nullable
    @Override
    public EntityReference<LivingEntity> getPersistentAngerTarget() {
        return this.persistentAngerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable EntityReference<LivingEntity> p_230259_1_) {
        this.persistentAngerTarget = p_230259_1_;
    }
    *///?}

    @Override
    public void addAdditionalSaveData(/*? if <1.21.10 {*/CompoundTag/*?} else {*//*ValueOutput*//*?}*/ data) {
        super.addAdditionalSaveData(data);
        data.putString("Variant", getVariant().getSerializedName());
        this.addPersistentAngerSaveData(data);
    }

    @Override
    public void readAdditionalSaveData(/*? if <1.21.10 {*/CompoundTag/*?} else {*//*ValueInput*//*?}*/ data) {
        super.readAdditionalSaveData(data);

        Variant variant = Variant.DEFAULT;

        //? if <=1.20.1 {
        if (data.contains("Type"))
            variant = Variant.values()[data.getInt("Type")];
        //?}
        //? if <1.21.10 {
        this.setVariant(CompoundTagUtil.getString(data, "Variant").map(Variant.CODEC::byName).orElse(variant));
        //?} else {
        /*this.setVariant(data.read("Variant", Variant.CODEC).orElse(variant));
        *///?}


        if (!level().isClientSide()) //FORGE: allow this entity to be read from nbt on client. (Fixes MC-189565)
            this.readPersistentAngerSaveData(level(), data);
    }
    @Override
    public void setTarget(@Nullable LivingEntity p_70624_1_) {
        if (this.getTarget() == null && p_70624_1_ != null) {
            this.ticksUntilNextAlert = ALERT_INTERVAL.sample(this.random);
        }

        //? if <1.21.5 {
        if (p_70624_1_ instanceof Player) {
            this.setLastHurtByPlayer((Player) p_70624_1_);
        }
        //?}

        super.setTarget(p_70624_1_);
    }

    @Override
    public void aiStep() {
        //? if <26.2 {
        this.updateSwingTime();
        //?}

        for (InteractionHand hand : InteractionHand.values()) {
            ItemStack item = getItemInHand(hand);
            if (item./*? if <1.20.5 {*/isEdible()/*?} else {*//*has(DataComponents.FOOD)*//*?}*/ && getHealth() < getMaxHealth()) {
                //? if <1.21.5 {
                eat(level(), item);
                 //?} else {
                /*this.heal(item.get(DataComponents.FOOD).nutrition());
                item.shrink(1);
                level().playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.PLAYER_BURP, SoundSource.PLAYERS, 0.5F, level().getRandom().nextFloat() * 0.1F + 0.9F);
                *///?}
            }
        }
        super.aiStep();
    }

    //? if <1.21.5 {
    public ItemStack eat(Level level, ItemStack itemStack/*? if >=1.20.5 {*//*, FoodProperties foodProperties*//*?}*/) {
        //? if <1.20.5 {
        this.heal(itemStack.getItem().getFoodProperties().getNutrition());
        //?} else {
        /*this.heal(foodProperties.nutrition());
        *///?}
        level.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.PLAYER_BURP, SoundSource.PLAYERS, 0.5F, level.random.nextFloat() * 0.1F + 0.9F);

        return super.eat(level, itemStack/*? if >=1.20.5 {*//*, foodProperties*//*?}*/);
    }
    //?}

    @Override
    protected void customServerAiStep(/*? if >=1.21.5 {*//*ServerLevel level*//*?}*/) {
        this.updatePersistentAnger((ServerLevel) level(), true);
        if (this.getTarget() != null) {
            this.maybeAlertOthers();
        }
        //? if <1.21.5 {
        if (this.isAngry()) {
            this.lastHurtByPlayerTime = this.tickCount;
        }
        //?}
    }

    private void maybeAlertOthers() {
        if (this.ticksUntilNextAlert > 0) {
            --this.ticksUntilNextAlert;
        } else {
            if (this.getSensing().hasLineOfSight(this.getTarget())) {
                this.alertOthers();
            }

            this.ticksUntilNextAlert = ALERT_INTERVAL.sample(this.random);
        }
    }

    private void alertOthers() {
        double d0 = this.getAttributeValue(Attributes.FOLLOW_RANGE);
        AABB axisalignedbb = AABB.unitCubeFromLowerCorner(this.position()).inflate(d0, 10.0D, d0);
        level().getEntitiesOfClass(Survivor.class, axisalignedbb).stream().filter((p_241408_1_) -> p_241408_1_ != this).filter((p_241407_0_) -> p_241407_0_.getTarget() == null).filter((p_241406_1_) -> !p_241406_1_.isAlliedTo(this.getTarget())).forEach((p_241405_1_) -> {
            p_241405_1_.setTarget(this.getTarget());
        });
    }

    @Override
    protected void populateDefaultEquipmentSlots(RandomSource randomSource, DifficultyInstance difficulty) {
        super.populateDefaultEquipmentSlots(randomSource, difficulty);
        if (this.random.nextFloat() < (level().getDifficulty() == Difficulty.HARD ? 0.45F : 0.20F)) {
            {
                int i = this.random.nextInt(3);

                if (i == 0) {
                    if (this.random.nextFloat() < 0.25F)
                        this.setItemSlot(EquipmentSlot.LEGS, new ItemStack(Items.IRON_LEGGINGS));
                    if (this.random.nextFloat() < 0.15F)
                        this.setItemSlot(EquipmentSlot.CHEST, new ItemStack(Items.IRON_CHESTPLATE));
                    if (this.random.nextFloat() < 0.3F)
                        this.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.IRON_HELMET));
                    this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.IRON_SWORD));
                } else {
                    this.setItemSlot(EquipmentSlot.LEGS, new ItemStack(Items.LEATHER_LEGGINGS));
                    this.setItemSlot(EquipmentSlot.HEAD, new ItemStack(Items.LEATHER_HELMET));
                    if (this.random.nextFloat() < 0.3F)
                        this.setItemSlot(EquipmentSlot.CHEST, new ItemStack(Items.LEATHER_CHESTPLATE));
                    this.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.STONE_SWORD));
                }
            }
        }
    }

    private static void equipSaddleInHorse(Horse horse) {
        //? if <1.20.5 {
        horse.equipSaddle(null);
         //?} else if <1.21.2 {
        /*horse.equipSaddle(Items.SADDLE.getDefaultInstance(), null);
        *///?} else {
        /*horse.setItemSlot(EquipmentSlot.SADDLE, Items.SADDLE.getDefaultInstance());
        *///?}
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficultyInstance, /*? if <1.21.5 {*/MobSpawnType/*?} else {*//*EntitySpawnReason*//*?}*/ mobSpawnType, @org.jetbrains.annotations.Nullable SpawnGroupData groupData/*? if <1.20.5 {*/, @org.jetbrains.annotations.Nullable CompoundTag compoundTag/*?}*/) {
        float f = difficultyInstance.getSpecialMultiplier();
        this.setCanPickUpLoot(this.random.nextFloat() < 0.55F * f);

        if (groupData == null)
            groupData = new Survivor.GroupData(true, true, Variant.random(level.getRandom(), level().dimension() == Level.NETHER));


        GroupData survivorentity$groupdata = (GroupData) groupData;

        this.setVariant(survivorentity$groupdata.variant);

        if (survivorentity$groupdata.canSpawnJockey) {
            if ((double) level.getRandom().nextFloat() < 0.05D) {
                List<Horse> list = level.getEntitiesOfClass(Horse.class, this.getBoundingBox().inflate(5.0D, 3.0D, 5.0D), EntitySelector.ENTITY_NOT_BEING_RIDDEN);
                if (!list.isEmpty()) {
                    Horse horse = list.get(0);
                    horse.setTamed(true);
                    if (!horse.isSaddled()) {
                        equipSaddleInHorse(horse);
                    }
                    this.startRiding(horse);
                }
            } else if ((double) level.getRandom().nextFloat() < 0.05D) {
                Horse horse = /*? if <26.2 {*/EntityType/*?} else {*//*EntityTypes*//*?}*/.HORSE.create(level()/*? if >=1.21.5 {*//*, EntitySpawnReason.JOCKEY*//*?}*/);
                if (horse != null) {
                    //? if <1.21.5 {
                    horse.moveTo(this.getX(), this.getY(), this.getZ(), this.getYHeadRot(), 0.0F);
                     //?} else {
                    /*horse.snapTo(position(), getYHeadRot(), 0.0f);
                    *///?}
                    horse.finalizeSpawn(level, difficultyInstance, /*? if <1.21.5 {*/MobSpawnType.JOCKEY/*?} else {*//*EntitySpawnReason.JOCKEY*//*?}*/, null/*? if <1.20.5 {*/, null/*?}*/);
                    horse.setTamed(true);
                    equipSaddleInHorse(horse);
                    this.startRiding(horse);
                    level.addFreshEntity(horse);
                }
            }

        }
        if (survivorentity$groupdata.isShouldSpawnBaby() && this.random.nextFloat() <= survivorentity$groupdata.getBabySpawnChance()) {
            this.setAge(-24000);
            setBaby(true);
        }

        populateDefaultEquipmentSlots(random, difficultyInstance);
        return super.finalizeSpawn(level, difficultyInstance, mobSpawnType, groupData/*? if <1.20.5 {*/, compoundTag/*?}*/);

    }

    //? if <1.20.5 {
    protected void dropCustomDeathLoot(DamageSource damageSource, int p_213333_2_, boolean bl) {
        super.dropCustomDeathLoot(damageSource, p_213333_2_, bl);
        dropChargedCreeperHead(damageSource);
    }
    //?} else if <1.21.10 {
    /*@Override
    protected void dropCustomDeathLoot(ServerLevel serverLevel, DamageSource damageSource, boolean bl) {
        super.dropCustomDeathLoot(serverLevel, damageSource, bl);
        dropChargedCreeperHead(damageSource);
    }
    *///?}

    //Note: That's done with loot table in newer versions
    //? if <1.21.10 {
    private void dropChargedCreeperHead(DamageSource damageSource) {
        Entity entity = damageSource.getEntity();
        if (entity instanceof Creeper creeperentity) {
            if (creeperentity.canDropMobsSkull()) {
                ItemStack itemstack = this.getSkull();
                if (!itemstack.isEmpty()) {
                    creeperentity.increaseDroppedSkulls();
                    this.spawnAtLocation(/*? if >=1.21.5 { *//*(ServerLevel) level(), *//*?}*/itemstack);
                }
            }
        }
    }
    //?}

    protected ItemStack getSkull() {
        return new ItemStack(Items.PLAYER_HEAD, 1);
    }

    @Override
    public SoundEvent getHurtSound(DamageSource ds) {
        if (getVariant().isFemale()) return MoZombiesRegistries.HURT_SURVIVOR_FEMALE.get();
        return MoZombiesRegistries.HURT_SURVIVOR.get();
    }

    @Override
    public SoundEvent getDeathSound() {
        return SoundEvents.PLAYER_DEATH;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.targetSelector.addGoal(2, new OpenDoorGoal(this, true));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(5, new MeleeAttackGoal(this, 1.0D, false));
        this.goalSelector.addGoal(8, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.targetSelector.addGoal(1, (new HurtByTargetGoal(this)).setAlertOthers());
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false, this::isAngryAt));
        this.targetSelector.addGoal(3, new ResetUniversalAngerTargetGoal<>(this, true));
        if (random.nextFloat() < 0.5F)
            this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Monster.class, true));
        else this.targetSelector.addGoal(3, new PanicGoal(this, 1.2D));
    }

    //? if <=1.20.5 {
    public double getMyRidingOffset() {
        return this.isBaby() ? 0.0D : -0.45D;
    }
    //?}

    public static class GroupData extends AgeableMobGroupData {
        public final boolean canSpawnJockey;
        public final Variant variant;

        public GroupData(boolean p_i231567_2_, boolean shouldSpawnBaby, Variant variant) {
            super(shouldSpawnBaby);
            this.canSpawnJockey = p_i231567_2_;
            this.variant = variant;
        }
    }

    public enum Variant implements StringRepresentable {
        MALE(0, "male", false),
        FEMALE(1, "female", true),
        EASTER_EGG(2, "easter_egg", false);
        public static final Variant DEFAULT = MALE;

        private static final IntFunction<Variant> BY_ID = ByIdMap.continuous(Variant::getId, values(), ByIdMap.OutOfBoundsStrategy.CLAMP);
        public static final EnumCodec<Variant> CODEC = StringRepresentable.fromEnum(Variant::values);

        private final int id;
        private final String name;
        private final boolean isSlim;

        Variant(int id, String name, boolean slim) {
            this.id = id;
            this.name = name;
            this.isSlim = slim;
        }

        public static Variant random(RandomSource random, boolean extraEasterEggChance) {
            return random.nextFloat() < 0.4f ? Variant.FEMALE : random.nextFloat() < (extraEasterEggChance ? 0.1 : 0.001f) ? Variant.EASTER_EGG : Variant.MALE;
        }

        public boolean isSlim() {
            return isSlim;
        }

        public boolean isFemale() {
            return this == FEMALE;
        }

        public int getId() {
            return id;
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }

}

