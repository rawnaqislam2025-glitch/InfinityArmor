package net.example.infinityarmor.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Inject(method = "damage", at = @At("HEAD"), cancellable = true)
    private void onDamage(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if ((Object)this instanceof PlayerEntity && hasFullSet((PlayerEntity)(Object)this)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "takeKnockback", at = @At("HEAD"), cancellable = true)
    private void onKnockback(float strength, double x, double z, CallbackInfo ci) {
        if ((Object)this instanceof PlayerEntity && hasFullSet((PlayerEntity)(Object)this)) {
            ci.cancel();
        }
    }

    private boolean hasFullSet(PlayerEntity player) {
        return player.getInventory().getArmorStack(3).getItem().toString().contains("infinity_helmet")
            && player.getInventory().getArmorStack(2).getItem().toString().contains("infinity_chestplate")
            && player.getInventory().getArmorStack(1).getItem().toString().contains("infinity_leggings")
            && player.getInventory().getArmorStack(0).getItem().toString().contains("infinity_boots");
    }
}