package com.example.esp;

import net.minecraft.client.option.KeyBinding;

public class Feature {
    public final String id;
    public final String label;
    public final int defaultKey;
    public boolean enabled;
    public final Runnable onToggle;
    public KeyBinding key;

    public Feature(String id, String label, int defaultKey, boolean enabled, Runnable onToggle) {
        this.id = id;
        this.label = label;
        this.defaultKey = defaultKey;
        this.enabled = enabled;
        this.onToggle = onToggle;
    }
}
