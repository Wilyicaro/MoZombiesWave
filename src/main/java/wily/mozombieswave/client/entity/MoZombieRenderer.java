package wily.mozombieswave.client.entity;

//? if <=1.21.10 {
import net.minecraft.client.model.ZombieModel;
import net.minecraft.world.entity.monster.Zombie;
//?} else {
/*import net.minecraft.client.model.monster.zombie.ZombieModel;
import net.minecraft.world.entity.monster.zombie.Zombie;
*///?}
//? if >=1.21.10 {
/*import net.minecraft.client.renderer.entity.ArmorModelSet;
*///?}
//? if >=26.1 {
/*import net.minecraft.client.resources.model.EquipmentClientInfo;
*///?}
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.AbstractZombieRenderer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
//? if >=1.21.5 {
/*import net.minecraft.client.renderer.entity.state.ZombieRenderState;
*///?}
import wily.mozombieswave.MoZombiesWave;
import wily.mozombieswave.entity.AbstractMoZombie;

import java.util.function.Function;

//? if <1.21.5 {
public class MoZombieRenderer<T extends AbstractMoZombie> extends AbstractZombieRenderer<T, ZombieModel<T>> {
//?} else {
/*public class MoZombieRenderer<T extends AbstractMoZombie> extends AbstractZombieRenderer<T, ZombieRenderState, ZombieModel<ZombieRenderState>> {
*///?}
    private final net.minecraft.resources.ResourceLocation location;
    //? if >=26.1 {
    /*private final net.minecraft.resources.ResourceLocation babyLocation;
    *///?}

    //? if <1.21.5 {
    public MoZombieRenderer(EntityRendererProvider.Context ctx, String name, ModelLayerLocation zombieModel, ModelLayerLocation innerArmorModel, ModelLayerLocation outerArmorModel, Function<ModelPart, ZombieModel<T>> layerConstructor) {
        super(ctx, layerConstructor.apply(ctx.bakeLayer(zombieModel)), layerConstructor.apply(ctx.bakeLayer(innerArmorModel)), layerConstructor.apply(ctx.bakeLayer(outerArmorModel)));
        this.location = MoZombiesWave.identifier("textures/entity/" + name + ".png");
    }

    public MoZombieRenderer(EntityRendererProvider.Context ctx, String name) {
        this(ctx, name, ModelLayers.ZOMBIE, ModelLayers.ZOMBIE_INNER_ARMOR, ModelLayers.ZOMBIE_OUTER_ARMOR, ZombieModel::new);
    }
    //?} else if <1.21.10 {
    /*public MoZombieRenderer(EntityRendererProvider.Context ctx, String name, ModelLayerLocation zombieModel, ModelLayerLocation babyZombieModel, ModelLayerLocation innerArmorModel, ModelLayerLocation outerArmorModel, ModelLayerLocation babyInnerArmorModel, ModelLayerLocation babyOuterArmorModel, Function<ModelPart, ZombieModel<ZombieRenderState>> layerConstructor) {
        super(ctx, layerConstructor.apply(ctx.bakeLayer(zombieModel)), layerConstructor.apply(ctx.bakeLayer(babyZombieModel)), layerConstructor.apply(ctx.bakeLayer(innerArmorModel)), layerConstructor.apply(ctx.bakeLayer(outerArmorModel)), layerConstructor.apply(ctx.bakeLayer(babyInnerArmorModel)), layerConstructor.apply(ctx.bakeLayer(babyOuterArmorModel)));
        this.location = MoZombiesWave.identifier("textures/entity/" + name + ".png");
    }

    public MoZombieRenderer(EntityRendererProvider.Context ctx, String name) {
        this(ctx, name, ModelLayers.ZOMBIE, ModelLayers.ZOMBIE_BABY, ModelLayers.ZOMBIE_INNER_ARMOR, ModelLayers.ZOMBIE_OUTER_ARMOR, ModelLayers.ZOMBIE_BABY_INNER_ARMOR, ModelLayers.ZOMBIE_BABY_OUTER_ARMOR, ZombieModel::new);
    }
    *///?} else {
    /*public MoZombieRenderer(EntityRendererProvider.Context ctx, String name, ModelLayerLocation zombieModel, ModelLayerLocation babyZombieModel, ArmorModelSet<ModelLayerLocation> armorModel, ArmorModelSet<ModelLayerLocation> babyArmorModel, Function<ModelPart, ZombieModel<ZombieRenderState>> layerConstructor) {
        super(ctx, layerConstructor.apply(ctx.bakeLayer(zombieModel)), layerConstructor.apply(ctx.bakeLayer(babyZombieModel)), armorModel.map(modelLocation -> layerConstructor.apply(ctx.bakeLayer(modelLocation))), babyArmorModel.map(modelLocation -> layerConstructor.apply(ctx.bakeLayer(modelLocation))));
        this.location = MoZombiesWave.identifier("textures/entity/" + name + ".png");
        //? if >=26.1 {
        /^this.babyLocation = MoZombiesWave.identifier("textures/entity/" + name + "_baby.png");
        ^///?}
    }

    public MoZombieRenderer(EntityRendererProvider.Context ctx, String name) {
        this(ctx, name, ModelLayers.ZOMBIE, ModelLayers.ZOMBIE_BABY, ModelLayers.ZOMBIE_ARMOR, ModelLayers.ZOMBIE_BABY_ARMOR, ZombieModel::new);
    }
    *///?}
    @Override
    public net.minecraft.resources.ResourceLocation getTextureLocation(/*? if <1.21.4 {*/Zombie/*?} else {*//*ZombieRenderState*//*?}*/ entity) {
        //? if >=26.1 {
        /*if (entity.isBaby) return babyLocation;
        *///?}
        return location;
    }

    //? if >=1.21.5 {
    /*public ZombieRenderState createRenderState() {
        return new ZombieRenderState();
    }
    *///?}
}
