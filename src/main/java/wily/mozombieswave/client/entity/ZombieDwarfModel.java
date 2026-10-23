package wily.mozombieswave.client.entity;

import net.minecraft.client.model.AnimationUtils;
import net.minecraft.client.model.HumanoidModel;
//? if <=1.21.10 {
import net.minecraft.client.model.ZombieModel;
//?} else {
/*import net.minecraft.client.model.monster.zombie.ZombieModel;
*///?}
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
//? if >=1.21.10 {
/*import net.minecraft.client.renderer.entity.ArmorModelSet;
 *///?}
//? if >=1.21.5 {
/*import net.minecraft.client.renderer.entity.state.ZombieRenderState;
*///?}
import wily.mozombieswave.MoZombiesWave;
import wily.mozombieswave.entity.ZombieDwarf;

import java.util.Set;
import java.util.function.Function;

//? if <1.21.5 {
public class ZombieDwarfModel extends ZombieModel<ZombieDwarf> {
//?} else {
/*public class ZombieDwarfModel extends ZombieModel<ZombieRenderState> {
*///?}
    public static final ModelLayerLocation DWARF = new ModelLayerLocation(MoZombiesWave.identifier("zombie_dwarf"), "main");
    //? if >=1.21.5 {
    /*public static final ModelLayerLocation DWARF_BABY = new ModelLayerLocation(MoZombiesWave.identifier("zombie_dwarf_baby"), "main");
    *///?}
    //? if <1.21.10 {
    public static final ModelLayerLocation DWARF_INNER_ARMOR = new ModelLayerLocation(MoZombiesWave.identifier("zombie_dwarf_inner_armor"), "main");
    public static final ModelLayerLocation DWARF_OUTER_ARMOR = new ModelLayerLocation(MoZombiesWave.identifier("zombie_dwarf_outer_armor"), "main");
    public static final ModelLayerLocation DWARF_BABY_INNER_ARMOR = new ModelLayerLocation(MoZombiesWave.identifier("zombie_dwarf_baby_inner_armor"), "main");
    public static final ModelLayerLocation DWARF_BABY_OUTER_ARMOR = new ModelLayerLocation(MoZombiesWave.identifier("zombie_dwarf_baby_outer_armor"), "main");
    //?} else {
    /*public static ArmorModelSet<ModelLayerLocation> createArmorModelSet(net.minecraft.resources.ResourceLocation location) {
        return new ArmorModelSet<>(
                new ModelLayerLocation(location, "helmet"),
                new ModelLayerLocation(location, "chestplate"),
                new ModelLayerLocation(location, "leggings"),
                new ModelLayerLocation(location, "boots"));
    }
    public static final ArmorModelSet<ModelLayerLocation> DWARF_ARMOR = createArmorModelSet(MoZombiesWave.identifier("zombie_dwarf_armor"));
    public static final ArmorModelSet<ModelLayerLocation> DWARF_BABY_ARMOR = createArmorModelSet(MoZombiesWave.identifier("zombie_dwarf_baby_armor"));


    public static ArmorModelSet<MeshDefinition> createArmorMeshSet(CubeDeformation cubeDeformation, CubeDeformation cubeDeformation2) {
        return createArmorMeshSet(ZombieDwarfModel::createMesh, /^? if >=26.1 {^//^ADULT_ARMOR_PARTS_PER_SLOT, ^//^?}^/cubeDeformation, cubeDeformation2);
    }
    *///?}
    public ZombieDwarfModel(ModelPart root) {
        super(root);
    }

    public static MeshDefinition createMesh(CubeDeformation cubeDeformation) {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, cubeDeformation)
                .texOffs(28, 0).addBox(-2.0F, 0.0F, -4.0F, 4.0F, 5.0F, 1.0F, new CubeDeformation(0F))
                .texOffs(24, 2).addBox(-1.0F, 5.0F, -4.0F, 2.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(24, 2).addBox(2.0F, 0.0F, -4.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0F)), PartPose.offset(0.0F, 4.0F, 0.0F));


        /*? if <1.21.9 {*/partdefinition/*?} else {*//*head*//*?}*/.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(32, 0).addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, 4.0F, 0.0F));

        partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(16, 16).addBox(-4.0F, -5.0F, -2.0F, 8.0F, 10.0F, 4.0F, cubeDeformation), PartPose.offset(0.0F, 9.0F, 0.0F));

        partdefinition.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(40, 16).addBox(-3.0F, -2.0F, -2.0F, 4.0F, 11.0F, 4.0F, cubeDeformation), PartPose.offset(-5.0F, 6.0F, 0.0F));
        partdefinition.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(40, 16).mirror().addBox(-1.0F, -2.0F, -2.0F, 4.0F, 11.0F, 4.0F, cubeDeformation), PartPose.offset(5.0F, 6.0F, 0.0F));

        partdefinition.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 16).mirror().addBox(1.9F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F, cubeDeformation).mirror(false), PartPose.offset(-1.9F, 14.0F, 0.0F));
        partdefinition.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 16).addBox(-5.9F, 0.0F, -2.0F, 4.0F, 10.0F, 4.0F, cubeDeformation), PartPose.offset(1.9F, 14.0F, 0.0F));

        return meshdefinition;
    }

    public static LayerDefinition createBodyLayer(CubeDeformation cubeDeformation, int y) {
        return LayerDefinition.create(createMesh(cubeDeformation), 64, y);
    }
}