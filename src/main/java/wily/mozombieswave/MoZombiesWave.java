package wily.mozombieswave;

//? if fabric {
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
//?} else if forge {
/*import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
//? if <1.21.10 {
/^import net.minecraftforge.eventbus.api.EventPriority;
^///?}
import net.minecraftforge.fml.common.Mod;
*///?} else if neoforge {
/*import net.neoforged.bus.api.EventPriority;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
*///?}
//? if <1.21.4 {
import net.minecraft.util.random.WeightedRandomList;
//?} else {
/*import net.minecraft.util.random.WeightedList;
import net.minecraft.util.random.Weighted;
*///?}
//? if >=26.2 {
/*import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.attribute.EnvironmentAttributes;
*///?}
import com.google.common.collect.ImmutableMap;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.Heightmap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import wily.factoryapi.FactoryAPI;
import wily.factoryapi.FactoryAPIPlatform;
import wily.factoryapi.FactoryEvent;
import wily.mozombieswave.entity.*;
import wily.mozombieswave.init.MoZombiesRegistries;
import wily.mozombieswave.mixin.base.MobSpawnSettingsAccessor;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

//? if forge || neoforge
//@Mod(MoZombiesWave.MOD_ID)
public class MoZombiesWave {
	public static final String MOD_ID = "mozombies_wave";
	public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

	public MoZombiesWave() {
		init();

		//? if forge || neoforge
		//if (FactoryAPI.isClient()) MoZombiesWaveClient.init();
	}

	public static void init() {
		MoZombiesRegistries.register();

		//I don't like the entities spawn being hardcoded, as the biomes are data-driven, but it's easier for parity between the mod loaders and for less repeated code
		//TODO: Make this configurable with a common config

		addEntitySpawn((c) -> c.is(BiomeTags.IS_TAIGA), MobCategory.MONSTER, () -> /*? if <26.2 {*/EntityType/*?} else {*//*EntityTypes*//*?}*/.GIANT, 3, 1, 2);
		addEntitySpawn((c) -> c.is(BiomeTags.IS_NETHER), MobCategory.MONSTER, MoZombiesRegistries.NETHER_ZOMBIE, 3, 1, 4);
		Predicate<Holder<Biome>> isOverworld = (c) -> c.is(BiomeTags.IS_OVERWORLD);
		addEntitySpawn(isOverworld, MobCategory.MONSTER, MoZombiesRegistries.DISCO_ZOMBIE, 6, 1, 4);
		addEntitySpawn(isOverworld, MobCategory.MONSTER, MoZombiesRegistries.ZOMBIE_CREEPER, 3, 1, 3);
		addEntitySpawn(isOverworld, MobCategory.MONSTER, MoZombiesRegistries.ZOMBIE_DWARF, 10, 1, 5);
		addEntitySpawn(isOverworld, MobCategory.MONSTER, MoZombiesRegistries.ZOMBIE_CHEF, 8, 1, 4);
		addEntitySpawn(isOverworld, MobCategory.MONSTER, MoZombiesRegistries.ZOMBIE_CYBORG, 5, 1, 4);
		addEntitySpawn(isOverworld, MobCategory.MONSTER, MoZombiesRegistries.ZOMBIE_HEROBRINE, 1, 1, 1);
		addEntitySpawn(isOverworld, MobCategory.MONSTER, MoZombiesRegistries.ZOMBIE_NOTCH, 2, 1, 1);
		addEntitySpawn(isOverworld, MobCategory.MONSTER, MoZombiesRegistries.ZOMBIE_KING, 4, 1, 2);
		addEntitySpawn(isOverworld, MobCategory.MONSTER, MoZombiesRegistries.ZOMBIE_KNIGHT, 3, 1, 4);
		addEntitySpawn(isOverworld, MobCategory.MONSTER, MoZombiesRegistries.ZOMBIE_MINER, 4, 2, 7);
		addEntitySpawn(isOverworld, MobCategory.MONSTER, MoZombiesRegistries.ZOMBIE_PA, 5, 1, 2);
		addEntitySpawn(isOverworld, MobCategory.MONSTER, MoZombiesRegistries.ZOMBIE_PIRATE, 7, 1, 3);
		addEntitySpawn(isOverworld, MobCategory.MONSTER, MoZombiesRegistries.ZOMBIE_ALCHEMIST, 5, 1, 1);

		addEntitySpawn((c) -> !c.is(BiomeTags.IS_OCEAN) && c.is(BiomeTags.IS_OVERWORLD), MobCategory.CREATURE, MoZombiesRegistries.SURVIVOR, 3, 1, 4);
		// For some reason, MobCategory.CREATURE doesn't allow it to spawn on the nether, even though striders don't have problems with it
		addEntitySpawn((c) -> c.is(Biomes.WARPED_FOREST) || c.is(Biomes.CRIMSON_FOREST), MobCategory.MONSTER, MoZombiesRegistries.SURVIVOR, 2, 1, 3);
		//? if fabric {
		registerSpawnPlacements(SpawnPlacements::register);
		registerEntityAttributes((e,a) -> FabricDefaultAttributeRegistry.register(e,a.get()));
		//?} else {
		/*//? if forge && <1.21.10 {
		/^FactoryAPIPlatform.getModEventBus().addListener(EventPriority.NORMAL, false, SpawnPlacementRegisterEvent.class, e -> registerSpawnPlacements(new SpawnPlacementRegistration() {
			@Override
			public <T extends Mob> void register(EntityType<T> entityType, /^¹? if <1.20.5 {¹^//^¹SpawnPlacements.Type¹^//^¹?} else {¹^/SpawnPlacementType/^¹?}¹^/ spawnPlacementType, Heightmap.Types types, SpawnPlacements.SpawnPredicate<T> spawnPredicate) {
				e.register(entityType, spawnPlacementType, types, spawnPredicate, SpawnPlacementRegisterEvent.Operation.AND);
			}
		}));
		^///?} else if forge {
		/^SpawnPlacementRegisterEvent.BUS.addListener(e -> registerSpawnPlacements(new SpawnPlacementRegistration() {
			@Override
			public <T extends Mob> void register(EntityType<T> entityType, SpawnPlacementType spawnPlacementType, Heightmap.Types types, SpawnPlacements.SpawnPredicate<T> spawnPredicate) {
				e.register(entityType, spawnPlacementType, types, spawnPredicate, SpawnPlacementRegisterEvent.Operation.AND);
			}
		}));
		^///?} else if neoforge {
		/^FactoryAPIPlatform.getModEventBus().addListener(EventPriority.NORMAL, false, RegisterSpawnPlacementsEvent.class, e -> registerSpawnPlacements(new SpawnPlacementRegistration() {
			@Override
			public <T extends Mob> void register(EntityType<T> entityType, SpawnPlacementType spawnPlacementType, Heightmap.Types types, SpawnPlacements.SpawnPredicate<T> spawnPredicate) {
				e.register(entityType, spawnPlacementType, types, spawnPredicate, RegisterSpawnPlacementsEvent.Operation.AND);
			}
		}));
		^///?}
		//? if forge && >=1.21.10 {
		/^EntityAttributeCreationEvent.BUS.addListener(e -> registerEntityAttributes(((type, supplier) -> e.put(type, supplier.get().build()))));
		^///?} else {
		FactoryAPIPlatform.getModEventBus().addListener(EventPriority.NORMAL, false, EntityAttributeCreationEvent.class, e -> registerEntityAttributes(((type, supplier) -> e.put(type, supplier.get().build()))));
		//?}
		FactoryEvent.serverStarted(server -> changeBiomeSpawns(server.registryAccess()));
		FactoryEvent.PlayerEvent.RELOAD_RESOURCES_EVENT.register(list -> changeBiomeSpawns(list.getServer().registryAccess()));
		*///?}
	}
	
	//? if forge || neoforge {
	/*record BiomeSpawnModification(Predicate<Holder<Biome>> context, MobCategory spawnGroup, Supplier<? extends EntityType<?>> entityType, int weight, int minGroupSize, int maxGroupSize) {

	}

	private static final List<BiomeSpawnModification> BIOME_SPAWN_MODIFICATIONS = new ArrayList<>();
	
	private static void changeBiomeSpawns(RegistryAccess registryAccess) {
		registryAccess.lookupOrThrow(Registries.BIOME).listElements().forEach(holder -> {
			MobSpawnSettingsAccessor accessor = ((MobSpawnSettingsAccessor) holder.value()./^? if <26.2 {^/getMobSettings()/^?} else {^//^getAttributes().get(EnvironmentAttributes.NATURAL_MOB_SPAWNS).argument()^//^?}^/);
			Map<MobCategory, List</^? if <1.21.5 {^/MobSpawnSettings.SpawnerData/^?} else {^//^Weighted<MobSpawnSettings.SpawnerData>^//^?}^/>> spawns = null;
			for (BiomeSpawnModification modification : BIOME_SPAWN_MODIFICATIONS) {
				if (modification.context.test(holder)) {
					if (spawns == null) spawns = accessor.getSpawners().entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, e -> new ArrayList<>(e.getValue().unwrap()), (a, b) -> a, LinkedHashMap::new));
					MobSpawnSettings.SpawnerData data = new MobSpawnSettings.SpawnerData(modification.entityType.get()/^? if <1.21.5 {^/, modification.weight/^?}^/, /^? if <26.2 {^/modification.minGroupSize, modification.maxGroupSize/^?} else {^//^UniformInt.of(modification.minGroupSize, modification.maxGroupSize)^//^?}^/);
//					LOGGER.warn("Adding spawner data {} to {} in {} biome", data, modification.spawnGroup.getName(), holder.key().location());
					spawns.computeIfAbsent(modification.spawnGroup, k -> new ArrayList<>()).add(/^? if <1.21.5 {^/data/^?} else {^//^new Weighted<>(data, modification.weight)^//^?}^/);
				}
			}

			if (spawns != null) {
				accessor.setSpawners(spawns.entrySet().stream().collect(ImmutableMap.toImmutableMap(Map.Entry::getKey, entry -> /^? if <1.21.5 {^/WeightedRandomList.create/^?} else {^//^WeightedList.of^//^?}^/(entry.getValue()))));
			}
		});
	}
	*///?}
	
	private static void addEntitySpawn(Predicate<Holder<Biome>> context, MobCategory spawnGroup, Supplier<? extends EntityType<?>> entityType, int weight, int minGroupSize, int maxGroupSize) {
		//? if fabric {
		BiomeModifications.addSpawn(ctx -> context.test(ctx./*? if <26.1 {*/getBiomeRegistryEntry()/*?} else {*//*getBiomeHolder()*//*?}*/), spawnGroup, entityType.get(), weight, minGroupSize, maxGroupSize);
		//?} else {
		/*BIOME_SPAWN_MODIFICATIONS.add(new BiomeSpawnModification(context, spawnGroup, entityType, weight, minGroupSize, maxGroupSize));
		*///?}
	}

	//? if <1.20.5 {
	private static SpawnPlacements.Type onGroundSpawnPlacement() {
		return SpawnPlacements.Type.ON_GROUND;
	}
	//?} else {
	/*private static SpawnPlacementType onGroundSpawnPlacement() {
		return SpawnPlacementTypes.ON_GROUND;
	}
	*///?}

	private static void registerSpawnPlacements(SpawnPlacementRegistration registration) {
		registration.register(MoZombiesRegistries.DISCO_ZOMBIE.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, AbstractMoZombie::checkMonsterSpawnRules);
		registration.register(MoZombiesRegistries.NETHER_ZOMBIE.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, AbstractMoZombie::checkMonsterSpawnRules);
		registration.register(MoZombiesRegistries.ZOMBIE_DWARF.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, AbstractMoZombie::checkMonsterSpawnRules);
		registration.register(MoZombiesRegistries.ZOMBIE_CHEF.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, AbstractMoZombie::checkMonsterSpawnRules);
		registration.register(MoZombiesRegistries.ZOMBIE_CYBORG.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, AbstractMoZombie::checkMonsterSpawnRules);
		registration.register(MoZombiesRegistries.ZOMBIE_HEROBRINE.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, AbstractMoZombie::checkMonsterSpawnRules);
		registration.register(MoZombiesRegistries.ZOMBIE_KING.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, AbstractMoZombie::checkMonsterSpawnRules);
		registration.register(MoZombiesRegistries.ZOMBIE_KNIGHT.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, AbstractMoZombie::checkMonsterSpawnRules);
		registration.register(MoZombiesRegistries.ZOMBIE_MINER.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, AbstractMoZombie::checkMonsterSpawnRules);
		registration.register(MoZombiesRegistries.ZOMBIE_PA.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, AbstractMoZombie::checkMonsterSpawnRules);
		registration.register(MoZombiesRegistries.ZOMBIE_PIRATE.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, AbstractMoZombie::checkMonsterSpawnRules);
		registration.register(MoZombiesRegistries.ZOMBIE_CREEPER.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ZombieCreeper::checkMonsterSpawnRules);
		registration.register(MoZombiesRegistries.ZOMBIE_NOTCH.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ZombieCreeper::checkMonsterSpawnRules);
		registration.register(MoZombiesRegistries.ZOMBIE_ALCHEMIST.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Survivor::checkMobSpawnRules);
		registration.register(MoZombiesRegistries.SURVIVOR.get(), onGroundSpawnPlacement(), Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Survivor::checkMobSpawnRules);
	}

	public static net.minecraft.resources.ResourceLocation identifier(String name){
		return FactoryAPI.createLocation(MOD_ID, name);
	}

	private static void registerEntityAttributes(AttributeRegistration attribute){
		attribute.register(MoZombiesRegistries.DISCO_ZOMBIE.get(), DiscoZombie::createAttributes);
		attribute.register(MoZombiesRegistries.ZOMBIE_DWARF.get(), ZombieDwarf::createAttributes);
		attribute.register(MoZombiesRegistries.ZOMBIE_CHEF.get(), ZombieChef::createAttributes);
		attribute.register(MoZombiesRegistries.ZOMBIE_CYBORG.get(), ZombieCyborg::createAttributes);
		attribute.register(MoZombiesRegistries.ZOMBIE_HEROBRINE.get(), ZombieHerobrine::createAttributes);
		attribute.register(MoZombiesRegistries.ZOMBIE_KING.get(), ZombieKing::createAttributes);
		attribute.register(MoZombiesRegistries.ZOMBIE_KNIGHT.get(), ZombieKnight::createAttributes);
		attribute.register(MoZombiesRegistries.ZOMBIE_MINER.get(), ZombieMiner::createAttributes);
		attribute.register(MoZombiesRegistries.ZOMBIE_NOTCH.get(), ZombieNotch::createAttributes);
		attribute.register(MoZombiesRegistries.ZOMBIE_PA.get(), ZombiePa::createAttributes);
		attribute.register(MoZombiesRegistries.ZOMBIE_PIRATE.get(), ZombiePirate::createAttributes);
		attribute.register(MoZombiesRegistries.NETHER_ZOMBIE.get(), NetherZombie::createAttributes);
		attribute.register(MoZombiesRegistries.SURVIVOR.get(), Survivor::createAttributes);
		attribute.register(MoZombiesRegistries.ZOMBIE_CREEPER.get(), ZombieCreeper::createAttributes);
		attribute.register(MoZombiesRegistries.ZOMBIE_ALCHEMIST.get(), ZombieAlchemist::createAttributes);
	}

	public interface AttributeRegistration {
		void register(EntityType<? extends LivingEntity> type, Supplier<AttributeSupplier.Builder> supplier);
	}

	public interface SpawnPlacementRegistration {
		<T extends Mob> void register(EntityType<T> entityType, /*? if <1.20.5 {*/SpawnPlacements.Type/*?} else {*//*SpawnPlacementType*//*?}*/ spawnPlacementType, Heightmap.Types types, SpawnPlacements.SpawnPredicate<T> spawnPredicate);
	}
}
