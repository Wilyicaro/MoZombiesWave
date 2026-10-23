package wily.mozombieswave.client;


import net.minecraft.network.chat.Component;
import wily.factoryapi.base.config.FactoryConfig;
import wily.factoryapi.base.config.FactoryConfigDisplay;

public class MoZombiesOptions {

    public static final FactoryConfig.StorageHandler CLIENT_STORAGE = new FactoryConfig.StorageHandler().withFile("mozombies_wave/client_options.json");;

    public static Component optionsName(String key) {
        return Component.translatable("options.mozombies_wave." + key);
    }

    public static final FactoryConfig<Boolean> oldDwarfZombieModel = FactoryConfig.toggleBuilder().key("oldDwarfZombieModel").displayFromKey(v -> FactoryConfigDisplay.toggleBuilder().build(optionsName(v))).defaultValue(false).buildAndRegister(CLIENT_STORAGE);
}
