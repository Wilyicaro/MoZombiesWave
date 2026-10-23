package wily.mozombieswave.mixin.base;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
//? if <=1.21.10 {
import net.minecraft.world.entity.monster.AbstractSkeleton;
 //?} else {
/*import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
*///?}
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import wily.mozombieswave.entity.Survivor;

@Mixin(AbstractSkeleton.class)
public class AbstractSkeletonMixin extends Monster {
    protected AbstractSkeletonMixin(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "registerGoals", at = @At("RETURN"))
    private void registerGoals(CallbackInfo ci) {
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Survivor.class, true));
    }
}
