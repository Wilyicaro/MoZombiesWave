package wily.mozombieswave.init;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
//? if <1.21.5 {
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
//?}
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import wily.mozombieswave.MoZombiesWave;

import java.util.List;
import java.util.Map;

public class VanillaRegistries {
    //? if <1.20.5 {
	public static ArmorMaterial getDiscoArmorMaterial() {
		return new ArmorMaterial() {
			@Override
			public int getDurabilityForType(ArmorItem.Type type) {
				return 65;
			}

			@Override
			public int getDefenseForType(ArmorItem.Type type) {
				return 1;
			}

			public int getEnchantmentValue() {
				return 15;
			}

			public SoundEvent getEquipSound() {
				return SoundEvents.ARMOR_EQUIP_GENERIC;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(Items.GLASS);
			}

			public String getName() {
				return MoZombiesWave.identifier("glasses").toString();
			}

			public float getToughness() {
				return 0;
			}

			public float getKnockbackResistance() {
				return 0;
			}
		};
	}
	//?} else if <1.21.5 {
    /*private static final Holder<ArmorMaterial> DISCO_ARMOR_MATERIAL = Registry.registerForHolder(
            BuiltInRegistries.ARMOR_MATERIAL,
            MoZombiesWave.identifier("disco"),
            new ArmorMaterial(Map.of(ArmorItem.Type.HELMET, 1), 15, SoundEvents.ARMOR_EQUIP_GENERIC, () -> Ingredient.of(Items.GLASS), List.of(new ArmorMaterial.Layer(MoZombiesWave.identifier("glasses"))), 0.0f, 0.0f)
    );

    public static Holder<ArmorMaterial> getDiscoArmorMaterial() {
        return DISCO_ARMOR_MATERIAL;
    }
    *///?}
}
