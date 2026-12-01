//? if >=26.1 {
/*package wily.mozombieswave.client.entity;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.world.entity.EquipmentSlot;

import java.util.function.Function;


/^*
 * Interface which changes the equipment layer type used in the equipment layer rendering, so it's possible to change the equipment layer texture.
 * <p>
 * Made with the only intention of fixing the armor texture in old baby models.
 ^/
public interface MutableHumanoidArmorLayer {
    LayerTypeOverride ADULT_TO_BABY_ARMOR_LAYER = ctx -> ctx.layerType() == EquipmentClientInfo.LayerType.HUMANOID_BABY ? ctx.slot() == EquipmentSlot.LEGS ? EquipmentClientInfo.LayerType.HUMANOID_LEGGINGS : EquipmentClientInfo.LayerType.HUMANOID : ctx.layerType();
    
    void setLayerTypeOverride(LayerTypeOverride layerType);

    record EquipmentRenderContext(EquipmentClientInfo.LayerType layerType, HumanoidRenderState renderState, EquipmentSlot slot) {

    }

    @FunctionalInterface
    interface LayerTypeOverride extends Function<EquipmentRenderContext, EquipmentClientInfo.LayerType> {

    }
}
*///?}