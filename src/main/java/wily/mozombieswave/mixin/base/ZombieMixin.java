package wily.mozombieswave.mixin.base;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
//? if <=1.21.10 {
import net.minecraft.world.entity.monster.Zombie;
 //?} else {
/*import net.minecraft.world.entity.monster.zombie.Zombie;
*///?}
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import wily.mozombieswave.entity.Survivor;
import wily.mozombieswave.entity.ZombieNotch;

@Mixin(Zombie.class)
public class ZombieMixin extends Monster {
    protected ZombieMixin(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "addBehaviourGoals", at = @At("RETURN"))
    private void addBehaviourGoals(CallbackInfo ci) {
        if (!((Object)this instanceof ZombieNotch))
            this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, ZombieNotch.class, true));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Survivor.class, true));
    }
}
