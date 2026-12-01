//? if >=26.1 {
/*package wily.mozombieswave.mixin.base;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.world.entity.EquipmentSlot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import wily.mozombieswave.client.entity.MutableHumanoidArmorLayer;

@Mixin(HumanoidArmorLayer.class)
public class HumanoidArmorLayerMixin implements MutableHumanoidArmorLayer {
    @Unique
    private LayerTypeOverride layerTypeOverride = null;

    @Override
    public void setLayerTypeOverride(LayerTypeOverride layerTypeOverride) {
        this.layerTypeOverride = layerTypeOverride;
    }

    @ModifyArg(method = "renderArmorPiece", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/layers/EquipmentLayerRenderer;renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;II)V"))
    private EquipmentClientInfo.LayerType changeRenderLayerType(EquipmentClientInfo.LayerType layerType, @Local(argsOnly = true) HumanoidRenderState state, @Local(argsOnly = true) EquipmentSlot slot) {
        if (layerTypeOverride != null)
            return layerTypeOverride.apply(new EquipmentRenderContext(layerType, state, slot));
        return layerType;
    }
}
*///?}