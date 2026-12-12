package com.example.esp;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;

public class EspClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        for (Feature f : Features.ALL) {
            f.key = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                    "key.espmod." + f.id, InputUtil.Type.KEYSYM, f.defaultKey, "category.espmod"));
        }

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            ClientPlayerEntity player = client.player;

            for (Feature f : Features.ALL) {
                while (f.key.wasPressed()) {
                    f.enabled = !f.enabled;
                    if (f.onToggle != null) f.onToggle.run();
                    if (player != null) {
                        player.sendMessage(Text.literal(f.label + ": " + (f.enabled ? "ВКЛ" : "ВЫКЛ")), true);
                    }
                }
            }

            if (player == null) return;

            if (Features.FULLBRIGHT.enabled && player.age % 100 == 0) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 400, 0, false, false, false));
            }

            if (Features.SPRINT.enabled && player.forwardSpeed > 0 && !player.isSneaking()
                    && !player.horizontalCollision && player.getHungerManager().getFoodLevel() > 6) {
                player.setSprinting(true);
            }
        });

        HudRenderCallback.EVENT.register((ctx, tickCounter) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.world == null || mc.options.hudHidden) return;

            int y = 4;
            for (Feature f : Features.ALL) {
                if (f.enabled) {
                    ctx.drawTextWithShadow(mc.textRenderer, f.label, 4, y, 0xFF55FF55);
                    y += 10;
                }
            }

            if (Features.RADAR.enabled) {
                y += 6;
                for (PlayerEntity p : mc.world.getPlayers()) {
                    if (p == mc.player) continue;
                    String line = p.getName().getString() + " - " + (int) mc.player.distanceTo(p) + " м";
                    ctx.drawTextWithShadow(mc.textRenderer, line, 4, y, 0xFFFFAA00);
                    y += 10;
                }
            }
        });
    }
}
