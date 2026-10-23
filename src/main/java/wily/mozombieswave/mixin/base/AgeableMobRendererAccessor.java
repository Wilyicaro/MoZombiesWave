//? if >=1.21.5 {
/*package wily.mozombieswave.mixin.base;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AgeableMobRenderer.class)
public interface AgeableMobRendererAccessor {

    @Accessor
    @Mutable
    void setAdultModel(EntityModel<?> entityModel);

    @Accessor
    @Mutable
    void setBabyModel(EntityModel<?> entityModel);
}
*///?}