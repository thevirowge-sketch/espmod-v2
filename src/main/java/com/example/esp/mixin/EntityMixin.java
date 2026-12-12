package com.example.esp.mixin;

import com.example.esp.Features;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @Inject(method = "isGlowing", at = @At("HEAD"), cancellable = true)
    private void espmod$glow(CallbackInfoReturnable<Boolean> cir) {
        Entity self = (Entity) (Object) this;
        if (self == MinecraftClient.getInstance().player) return;
        if ((Features.PLAYER_ESP.enabled && self instanceof PlayerEntity)
                || (Features.MOB_ESP.enabled && self instanceof MobEntity)
                || (Features.ITEM_ESP.enabled && self instanceof ItemEntity)) {
            cir.setReturnValue(true);
        }
    }
}
