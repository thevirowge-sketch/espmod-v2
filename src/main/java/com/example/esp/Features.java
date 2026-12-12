package com.example.esp;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.effect.StatusEffects;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class Features {
    public static final Feature PLAYER_ESP = new Feature("player_esp", "Игроки ESP", GLFW.GLFW_KEY_V, true, null);
    public static final Feature MOB_ESP = new Feature("mob_esp", "Мобы ESP", GLFW.GLFW_KEY_B, false, null);
    public static final Feature ITEM_ESP = new Feature("item_esp", "Предметы ESP", GLFW.GLFW_KEY_I, false, null);
    public static final Feature FULLBRIGHT = new Feature("fullbright", "Яркость", GLFW.GLFW_KEY_G, false, Features::onFullbright);
    public static final Feature SPRINT = new Feature("sprint", "Авто-спринт", GLFW.GLFW_KEY_R, false, null);
    public static final Feature HITBOXES = new Feature("hitboxes", "Хитбоксы", GLFW.GLFW_KEY_H, false, Features::applyHitboxes);
    public static final Feature RADAR = new Feature("radar", "Радар игроков", GLFW.GLFW_KEY_J, true, null);

    public static final List<Feature> ALL = List.of(PLAYER_ESP, MOB_ESP, ITEM_ESP, FULLBRIGHT, SPRINT, HITBOXES, RADAR);

    private static void onFullbright() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (!FULLBRIGHT.enabled && mc.player != null) {
            mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
        }
    }

    public static void applyHitboxes() {
        MinecraftClient.getInstance().getEntityRenderDispatcher().setRenderHitboxes(HITBOXES.enabled);
    }
}
