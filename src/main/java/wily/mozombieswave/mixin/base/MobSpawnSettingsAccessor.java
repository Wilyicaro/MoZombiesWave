package wily.mozombieswave.mixin.base;

import net.minecraft.util.random./*? if <1.21.5 {*/WeightedRandomList/*?} else {*//*WeightedList*//*?}*/;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.MobSpawnSettings;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

@Mixin(MobSpawnSettings.class)
public interface MobSpawnSettingsAccessor {

    @Mutable
    @Accessor(/*? if <26.2 {*/"spawners"/*?} else {*//*"spawnsByCategory"*//*?}*/)
    void setSpawners(Map<MobCategory, /*? if <1.21.5 {*/WeightedRandomList/*?} else {*//*WeightedList*//*?}*/<MobSpawnSettings.SpawnerData>> mobSettings);

    @Accessor(/*? if <26.2 {*/"spawners"/*?} else {*//*"spawnsByCategory"*//*?}*/)
    Map<MobCategory, /*? if <1.21.5 {*/WeightedRandomList/*?} else {*//*WeightedList*//*?}*/<MobSpawnSettings.SpawnerData>> getSpawners();
}
