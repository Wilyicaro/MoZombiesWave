package wily.mozombieswave.init;

//? if >=1.21.5 {
/*import net.minecraft.core.component.DataComponents;
*///?}
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.*;
import net.minecraft.world.item.*;
import wily.factoryapi.FactoryAPIPlatform;
import wily.factoryapi.base.RegisterListing;
import wily.mozombieswave.MoZombiesWave;
import wily.mozombieswave.entity.*;

import java.util.function.Supplier;


public class MoZombiesRegistries {

	private static final RegisterListing<Item> ITEMS = FactoryAPIPlatform.createRegister(MoZombiesWave.MOD_ID, BuiltInRegistries.ITEM);
	private static final RegisterListing<EntityType<?>> ENTITIES = FactoryAPIPlatform.createRegister(MoZombiesWave.MOD_ID, BuiltInRegistries.ENTITY_TYPE);
	private static final RegisterListing<CreativeModeTab> TABS = FactoryAPIPlatform.createRegister(MoZombiesWave.MOD_ID, BuiltInRegistries.CREATIVE_MODE_TAB);
	private static final RegisterListing<SoundEvent> SOUND_EVENTS = FactoryAPIPlatform.createRegister(MoZombiesWave.MOD_ID, BuiltInRegistries.SOUND_EVENT);

	public static final RegisterListing.Holder<CreativeModeTab> ITEM_GROUP = TABS.add("mozombies_wave_creative_tab",()-> new CreativeModeTab.Builder(CreativeModeTab.Row.TOP, 0).title(Component.translatable("itemGroup." + MoZombiesWave.MOD_ID + ".tab")).icon(() -> MoZombiesRegistries.DISCO_GLASSES.get().getDefaultInstance()).displayItems(((itemDisplayParameters, output) -> ITEMS.forEach(h-> output.accept(h.get().getDefaultInstance())))).build());


	private static <T extends Entity> EntityType<T> zombieEntityType(EntityType.EntityFactory<T> entityFactory, net.minecraft.resources.ResourceLocation location) {
		return buildEntityType(EntityType.Builder.of(entityFactory, MobCategory.MONSTER)
				.sized(0.6F, 1.95F)
				//? if >=1.20.5 {
				/*.eyeHeight(1.74F)
				.passengerAttachments(2.0125F)
				.ridingOffset(-0.7F)
				*///?}
				.clientTrackingRange(8),
				location);
	}

	private static <T extends Entity> EntityType<T> buildEntityType(EntityType.Builder<T> builder, net.minecraft.resources.ResourceLocation location) {
		return builder.build(/*? if <1.21.5 {*/""/*?} else {*//*ResourceKey.create(Registries.ENTITY_TYPE, location)*//*?}*/);
	}

	private static Item.Properties itemProperties(net.minecraft.resources.ResourceLocation id) {
		return FactoryAPIPlatform.setupItemProperties(new Item.Properties(), id);
	}

	private static Item createDiscoGlasses(net.minecraft.resources.ResourceLocation id) {
		//? if <1.21.5 {
		return new ArmorItem(VanillaRegistries.getDiscoArmorMaterial(), ArmorItem.Type.HELMET, new Item.Properties());
		//?} else {
		/*return new Item(itemProperties(id).enchantable(15).component(DataComponents.EQUIPPABLE, net.minecraft.world.item.equipment.Equippable.builder(EquipmentSlot.HEAD).setEquipSound(SoundEvents.ARMOR_EQUIP_GENERIC).setAsset(ResourceKey.create(net.minecraft.world.item.equipment.EquipmentAssets.ROOT_ID, MoZombiesWave.identifier("glasses"))).build()).repairable(Items.GLASS));
		*///?}
	}

	public static final RegisterListing.Holder<Item> DISCO_GLASSES = ITEMS.add("disco_glasses", MoZombiesRegistries::createDiscoGlasses);

	public static final RegisterListing.Holder<EntityType<DiscoZombie>> DISCO_ZOMBIE = ENTITIES.add("disco_zombie", id -> zombieEntityType(DiscoZombie::new, id));
	public static final RegisterListing.Holder<Item> DISCO_ZOMBIE_SPAWN_EGG = ITEMS.add("disco_zombie_spawn_egg", id -> getPlatformSpawnEggInstance(DISCO_ZOMBIE, -3342388, -16777216, itemProperties(id)));

	public static final RegisterListing.Holder<EntityType<ZombieChef>> ZOMBIE_CHEF = ENTITIES.add("zombie_chef", id -> zombieEntityType(ZombieChef::new, id));
	public static final RegisterListing.Holder<Item> ZOMBIE_CHEF_SPAWN_EGG = ITEMS.add("zombie_chef_spawn_egg", id -> getPlatformSpawnEggInstance(ZOMBIE_CHEF, -3342388, -6750208, itemProperties(id)));

	public static final RegisterListing.Holder<EntityType<ZombieCyborg>> ZOMBIE_CYBORG = ENTITIES.add("zombie_cyborg", id -> zombieEntityType(ZombieCyborg::new, id));
	public static final RegisterListing.Holder<Item> ZOMBIE_CYBORG_SPAWN_EGG = ITEMS.add("zombie_cyborg_spawn_egg", id -> getPlatformSpawnEggInstance(ZOMBIE_CYBORG, -10066330, -6750208, itemProperties(id)));

	public static final RegisterListing.Holder<EntityType<ZombieHerobrine>> ZOMBIE_HEROBRINE = ENTITIES.add("zombie_herobrine", id -> zombieEntityType(ZombieHerobrine::new, id));
	public static final RegisterListing.Holder<Item> ZOMBIE_HEROBRINE_SPAWN_EGG = ITEMS.add("zombie_herobrine_spawn_egg", id -> getPlatformSpawnEggInstance(ZOMBIE_HEROBRINE, -16751104, -16751002, itemProperties(id)));

	public static final RegisterListing.Holder<EntityType<ZombieKing>> ZOMBIE_KING = ENTITIES.add("zombie_king", id -> zombieEntityType(ZombieKing::new, id));
	public static final RegisterListing.Holder<Item> ZOMBIE_KING_SPAWN_EGG = ITEMS.add("zombie_king_spawn_egg", id -> getPlatformSpawnEggInstance(ZOMBIE_KING, -16751104, -3355648, itemProperties(id)));

	public static final RegisterListing.Holder<EntityType<ZombieKnight>> ZOMBIE_KNIGHT = ENTITIES.add("zombie_knight", id -> zombieEntityType(ZombieKnight::new, id));
	public static final RegisterListing.Holder<Item> ZOMBIE_KNIGHT_SPAWN_EGG = ITEMS.add("zombie_knight_spawn_egg", id -> getPlatformSpawnEggInstance(ZOMBIE_KNIGHT, -16738048, -10066330, itemProperties(id)));

	public static final RegisterListing.Holder<EntityType<ZombieMiner>> ZOMBIE_MINER = ENTITIES.add("zombie_miner", id -> zombieEntityType(ZombieMiner::new, id));
	public static final RegisterListing.Holder<Item> ZOMBIE_MINER_SPAWN_EGG = ITEMS.add("zombie_miner_spawn_egg", id -> getPlatformSpawnEggInstance(ZOMBIE_MINER, -6750208, -13434676, itemProperties(id)));

	public static final RegisterListing.Holder<EntityType<ZombieNotch>> ZOMBIE_NOTCH = ENTITIES.add("zombie_notch", id -> zombieEntityType(ZombieNotch::new, id));
	public static final RegisterListing.Holder<Item> ZOMBIE_NOTCH_SPAWN_EGG = ITEMS.add("zombie_notch_spawn_egg", id -> getPlatformSpawnEggInstance(ZOMBIE_NOTCH, -11851502, -16738048, itemProperties(id)));

	public static final RegisterListing.Holder<EntityType<ZombiePa>> ZOMBIE_PA = ENTITIES.add("zombie_pa", id -> zombieEntityType(ZombiePa::new, id));
	public static final RegisterListing.Holder<Item> ZOMBIE_PA_SPAWN_EGG = ITEMS.add("zombie_pa_spawn_egg", id -> getPlatformSpawnEggInstance(ZOMBIE_PA, -10066330, -16737997, itemProperties(id)));

	public static final RegisterListing.Holder<EntityType<ZombiePirate>> ZOMBIE_PIRATE = ENTITIES.add("zombie_pirate", id -> zombieEntityType(ZombiePirate::new, id));
	public static final RegisterListing.Holder<Item> ZOMBIE_PIRATE_SPAWN_EGG = ITEMS.add("zombie_pirate_spawn_egg", id -> getPlatformSpawnEggInstance(ZOMBIE_PIRATE, -16738048, -10092544, itemProperties(id)));

	public static final RegisterListing.Holder<EntityType<ZombieDwarf>> ZOMBIE_DWARF = ENTITIES.add("zombie_dwarf", id -> zombieEntityType(ZombieDwarf::new, id));
	public static final RegisterListing.Holder<Item> ZOMBIE_DWARF_SPAWN_EGG = ITEMS.add("zombie_dwarf_spawn_egg", id -> getPlatformSpawnEggInstance(ZOMBIE_DWARF, -3355444, -16738048, itemProperties(id)));

	public static final RegisterListing.Holder<EntityType<NetherZombie>> NETHER_ZOMBIE = ENTITIES.add("nether_zombie", id -> zombieEntityType(NetherZombie::new, id));
	public static final RegisterListing.Holder<Item> NETHER_ZOMBIE_SPAWN_EGG = ITEMS.add("nether_zombie_spawn_egg", id -> getPlatformSpawnEggInstance(NETHER_ZOMBIE, -10092544, -13434880, itemProperties(id)));

	public static final RegisterListing.Holder<EntityType<ZombieCreeper>> ZOMBIE_CREEPER = ENTITIES.add("zombie_creeper", id -> buildEntityType(EntityType.Builder.of(ZombieCreeper::new, MobCategory.MONSTER).sized(0.6f, 1.7f).clientTrackingRange(8), id));
	public static final RegisterListing.Holder<Item> ZOMBIE_CREEPER_SPAWN_EGG = ITEMS.add("zombie_creeper_spawn_egg", id -> getPlatformSpawnEggInstance(ZOMBIE_CREEPER, -16724992, -16724788, itemProperties(id)));

	public static final RegisterListing.Holder<EntityType<ZombieAlchemist>> ZOMBIE_ALCHEMIST = ENTITIES.add("zombie_alchemist", id -> zombieEntityType(ZombieAlchemist::new, id));
	public static final RegisterListing.Holder<Item> ZOMBIE_ALCHEMIST_SPAWN_EGG = ITEMS.add("zombie_alchemist_spawn_egg", id -> getPlatformSpawnEggInstance(ZOMBIE_ALCHEMIST, -16738048, 0x4848AF, itemProperties(id)));

	public static final RegisterListing.Holder<SoundEvent> HURT_SURVIVOR =  SOUND_EVENTS.add("hurt_survivor", () -> SoundEvent.createVariableRangeEvent(MoZombiesWave.identifier("hurt_survivor")));
	public static final RegisterListing.Holder<SoundEvent> HURT_SURVIVOR_FEMALE = SOUND_EVENTS.add("hurt_survivor_female", () -> SoundEvent.createVariableRangeEvent(MoZombiesWave.identifier("hurt_survivor_female")));

	public static final RegisterListing.Holder<Item> GIANT_SPAWN_EGG = ITEMS.add("giant_spawn_egg", id -> getPlatformSpawnEggInstance(() -> /*? if <26.2 {*/EntityType/*?} else {*//*EntityTypes*//*?}*/.GIANT, 44975, 7969893, itemProperties(id)));

	public static final RegisterListing.Holder<EntityType<Survivor>> SURVIVOR = ENTITIES.add("survivor", id -> buildEntityType(EntityType.Builder.of(Survivor::new, MobCategory.CREATURE).sized(0.6f, 1.8f)/*? if >=1.20.5 {*//*.ridingOffset(-0.7F)*//*?}*/.clientTrackingRange(10), id));
	public static final RegisterListing.Holder<Item> SURVIVOR_SPAWN_EGG = ITEMS.add("survivor_spawn_egg", id -> getPlatformSpawnEggInstance(SURVIVOR, -9611202, -12053227, itemProperties(id)));


	public static void register() {
		ENTITIES.register();
		ITEMS.register();
		SOUND_EVENTS.register();
		TABS.register();
	}

	public static <T extends Mob> SpawnEggItem getPlatformSpawnEggInstance(Supplier<? extends EntityType<T>> entityType, int i, int j, Item.Properties properties){
		//? if fabric || >=1.21.3 {
		return new SpawnEggItem(/*? if <1.21.10 {*/entityType.get(), /*?}*//*? if <1.21.5 {*/i, j, /*?}*/properties/*? if >=1.21.10 {*//*.spawnEgg(entityType.get())*//*?}*/);
		//?} else if forge {
		/*return new net.minecraftforge.common.ForgeSpawnEggItem(entityType, /^? if <1.21.5 {^//^i, j, ^//^?}^/properties);
		*///?} else neoforge {
		/*return new net.neoforged.neoforge.common.DeferredSpawnEggItem(entityType, /^? if <1.21.5 {^//^i, j, ^//^?}^/properties);
		*///?}
	}
}
