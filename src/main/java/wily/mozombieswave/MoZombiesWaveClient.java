package wily.mozombieswave;


import com.google.common.collect.ImmutableMap;
import net.minecraft.client.model.HumanoidModel;
//? if <=1.21.10 {
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.ZombieModel;
//?} else {
/*import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.model.monster.zombie.ZombieModel;
*///?}
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
//? if >=1.21.10 {
/*import net.minecraft.client.renderer.entity.ArmorModelSet;
 *///?}
import net.minecraft.client.renderer.entity.CreeperRenderer;
import wily.factoryapi.FactoryAPIClient;
import wily.mozombieswave.client.MoZombiesOptions;
import wily.mozombieswave.client.entity.MoZombieRenderer;
import wily.mozombieswave.client.entity.SurvivorRenderer;
import wily.mozombieswave.client.entity.ZombieDwarfModel;
import wily.mozombieswave.init.MoZombiesRegistries;


public class MoZombiesWaveClient {
	private static final net.minecraft.resources.ResourceLocation ZOMBIE_CREEPER_TEXTURE = MoZombiesWave.identifier("textures/entity/zombie_creeper.png");

	public static void init() {
		MoZombiesOptions.CLIENT_STORAGE.load();

		FactoryAPIClient.registerLayerDefinition(ZombieDwarfModel.DWARF, () -> ZombieDwarfModel.createBodyLayer(new CubeDeformation(0), 64));
		//? if <1.21.10 {
		FactoryAPIClient.registerLayerDefinition(ZombieDwarfModel.DWARF_INNER_ARMOR, () -> ZombieDwarfModel.createBodyLayer(new CubeDeformation(0.5f), 32));
		FactoryAPIClient.registerLayerDefinition(ZombieDwarfModel.DWARF_OUTER_ARMOR, () -> ZombieDwarfModel.createBodyLayer(new CubeDeformation(1.0f), 32));
		//?} else {
		/*ArmorModelSet<
				LayerDefinition> armorModelSet = ZombieDwarfModel.createArmorMeshSet(new CubeDeformation(0.5f), new CubeDeformation(1.0f)).map((meshDefinition) -> LayerDefinition.create(meshDefinition, 64, 32));
		ImmutableMap.Builder<ModelLayerLocation, LayerDefinition> builder = ImmutableMap.builder();
		ZombieDwarfModel.DWARF_ARMOR.putFrom(armorModelSet, builder);
		*///?}
		//? if >=1.21.5 {
		/*//? if >=26.1 {
		/^FactoryAPIClient.registerLayerDefinition(ZombieDwarfModel.DWARF_BABY, () -> net.minecraft.client.model.monster.zombie.BabyZombieModel.createBodyLayer(new CubeDeformation(0)));
		^///?} else {
		FactoryAPIClient.registerLayerDefinition(ZombieDwarfModel.DWARF_BABY, () -> ZombieDwarfModel.createBodyLayer(new CubeDeformation(0), 64).apply(HumanoidModel.BABY_TRANSFORMER));
		//?}
		//? if <1.21.10 {
		FactoryAPIClient.registerLayerDefinition(ZombieDwarfModel.DWARF_BABY_INNER_ARMOR, () -> ZombieDwarfModel.createBodyLayer(new CubeDeformation(0.5f), 32).apply(HumanoidModel.BABY_TRANSFORMER));
		FactoryAPIClient.registerLayerDefinition(ZombieDwarfModel.DWARF_BABY_OUTER_ARMOR, () -> ZombieDwarfModel.createBodyLayer(new CubeDeformation(1.0f), 32).apply(HumanoidModel.BABY_TRANSFORMER));
		//?} else if <26.1 {
		/^ArmorModelSet<LayerDefinition> babyDwarfArmorSet = armorModelSet.map(layerDefinition -> layerDefinition.apply(HumanoidModel.BABY_TRANSFORMER));
		ZombieDwarfModel.DWARF_BABY_ARMOR.putFrom(babyDwarfArmorSet, builder);
		^///?} else {
		/^ArmorModelSet<LayerDefinition> babyDwarfArmorSet = ZombieDwarfModel.createBabyArmorMeshSet(new CubeDeformation(-0.1F, 0.5F, 0.3F), new CubeDeformation(-0.1F, 0.5F, 0.3F)).map((meshDefinition) -> LayerDefinition.create(meshDefinition, 64, 64));
		ZombieDwarfModel.DWARF_BABY_ARMOR.putFrom(babyDwarfArmorSet, builder);
		^///?}
		FactoryAPIClient.registerLayerDefinition(SurvivorRenderer.SURVIVOR_BABY, () -> LayerDefinition.create(PlayerModel.createMesh(CubeDeformation.NONE, false), 64, 64).apply(HumanoidModel.BABY_TRANSFORMER));
		FactoryAPIClient.registerLayerDefinition(SurvivorRenderer.SURVIVOR_SLIM_BABY, () -> LayerDefinition.create(PlayerModel.createMesh(CubeDeformation.NONE, true), 64, 64).apply(HumanoidModel.BABY_TRANSFORMER));
		//? if >=1.21.10 {
		/^ArmorModelSet<LayerDefinition> survivorBabyArmorSet = HumanoidModel.createArmorMeshSet(new CubeDeformation(0.5f), new CubeDeformation(1.0f)).map((meshDefinition) -> LayerDefinition.create(meshDefinition, 64, 32)).map(layerDefinition -> layerDefinition.apply(HumanoidModel.BABY_TRANSFORMER));
		SurvivorRenderer.SURVIVOR_BABY_ARMOR.putFrom(survivorBabyArmorSet, builder);
		SurvivorRenderer.SURVIVOR_SLIM_BABY_ARMOR.putFrom(survivorBabyArmorSet, builder);
		builder.build().forEach((location, definition) -> FactoryAPIClient.registerLayerDefinition(location, () -> definition));
		^///?}
		*///?}
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.DISCO_ZOMBIE, ctx -> new MoZombieRenderer<>(ctx, "disco_zombie"));
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.NETHER_ZOMBIE, ctx -> new MoZombieRenderer<>(ctx, "nether_zombie"));
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_CHEF, ctx -> new MoZombieRenderer<>(ctx, "zombie_chef"));
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_CYBORG, ctx -> new MoZombieRenderer<>(ctx, "zombie_cyborg"));
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_HEROBRINE, ctx -> new MoZombieRenderer<>(ctx, "zombie_herobrine"));
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_KING, ctx -> new MoZombieRenderer<>(ctx, "zombie_king"));
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_KNIGHT, ctx -> new MoZombieRenderer<>(ctx, "zombie_knight"));
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_MINER, ctx -> new MoZombieRenderer<>(ctx, "zombie_miner"));
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_NOTCH, ctx -> new MoZombieRenderer<>(ctx, "zombie_notch"));
		//? if <1.21.5 {
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_PA, ctx -> new MoZombieRenderer<>(ctx, "zombie_pa", ModelLayers.HUSK, ModelLayers.HUSK_INNER_ARMOR, ModelLayers.HUSK_OUTER_ARMOR, ZombieModel::new));
		//?} else if <1.21.10 {
		/*FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_PA, ctx -> new MoZombieRenderer<>(ctx, "zombie_pa", ModelLayers.HUSK, ModelLayers.HUSK_BABY, ModelLayers.HUSK_INNER_ARMOR, ModelLayers.HUSK_OUTER_ARMOR, ModelLayers.HUSK_BABY_INNER_ARMOR, ModelLayers.HUSK_BABY_OUTER_ARMOR, ZombieModel::new));
		*///?} else {
		/*FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_PA, ctx -> new MoZombieRenderer<>(ctx, "zombie_pa", ModelLayers.HUSK, ModelLayers.HUSK_BABY, ModelLayers.HUSK_ARMOR, ModelLayers.HUSK_BABY_ARMOR, ZombieModel::new));
		*///?}
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_PIRATE, ctx -> new MoZombieRenderer<>(ctx, "zombie_pirate"));
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_ALCHEMIST, ctx -> new MoZombieRenderer<>(ctx, "zombie_alchemist"));
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.SURVIVOR, SurvivorRenderer::new);
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_CREEPER, d -> new CreeperRenderer(d) {
			@Override
			public net.minecraft.resources.ResourceLocation getTextureLocation(/*? if <1.21.5 {*/net.minecraft.world.entity.monster.Creeper/*?} else {*//*net.minecraft.client.renderer.entity.state.CreeperRenderState*//*?}*/ creeper) {
				return ZOMBIE_CREEPER_TEXTURE;
			}
		});
		//? if <1.21.5 {
		FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_DWARF, ctx -> MoZombiesOptions.oldDwarfZombieModel.get() ? new MoZombieRenderer<>(ctx, "zombie_dwarf") : new MoZombieRenderer<>(ctx, "zombie_dwarf", ZombieDwarfModel.DWARF, ZombieDwarfModel.DWARF_OUTER_ARMOR, ZombieDwarfModel.DWARF_INNER_ARMOR, ZombieDwarfModel::new));
		 //?} else if <1.21.10 {
		/*FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_DWARF, ctx -> MoZombiesOptions.oldDwarfZombieModel.get() ? new MoZombieRenderer<>(ctx, "zombie_dwarf") : new MoZombieRenderer<>(ctx, "zombie_dwarf", ZombieDwarfModel.DWARF, ZombieDwarfModel.DWARF_BABY,  ZombieDwarfModel.DWARF_OUTER_ARMOR, ZombieDwarfModel.DWARF_INNER_ARMOR, ZombieDwarfModel.DWARF_BABY_OUTER_ARMOR, ZombieDwarfModel.DWARF_BABY_INNER_ARMOR, ZombieDwarfModel::new));
		 *///?} else {
		/*FactoryAPIClient.registerEntityRenderer(MoZombiesRegistries.ZOMBIE_DWARF, ctx ->  MoZombiesOptions.oldDwarfZombieModel.get() ? new MoZombieRenderer<>(ctx, "zombie_dwarf") : new MoZombieRenderer<>(ctx, "zombie_dwarf", ZombieDwarfModel.DWARF, ZombieDwarfModel.DWARF_BABY,  ZombieDwarfModel.DWARF_ARMOR, ZombieDwarfModel.DWARF_BABY_ARMOR, ZombieDwarfModel::new));
		*///?}
	}

	//? if >=1.21.10 {
	/*public static ArmorModelSet<ModelLayerLocation> createArmorModelSet(net.minecraft.resources.ResourceLocation location) {
		return new ArmorModelSet<>(
				new ModelLayerLocation(location, "helmet"),
				new ModelLayerLocation(location, "chestplate"),
				new ModelLayerLocation(location, "leggings"),
				new ModelLayerLocation(location, "boots"));
	}
	*///?}
}
