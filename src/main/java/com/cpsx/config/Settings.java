package com.cpsx.config;

/** Plain data object stored in config/cpsx.json. Field initialisers are the defaults. */
public class Settings {
    public static final float[] SCALES = {0.75F, 1.0F, 1.25F, 1.5F};

    public boolean enabled = true;
    public int multiplier = 1;
    public boolean hudEnabled = true;
    public boolean showMultiplier = true;
    public boolean showCounter = true;
    public boolean animations = true;
    public float guiScale = 1.0F;
    public int menuPosition = 1; // 0 left, 1 centre, 2 right
    public float hudX = 0.01F;   // fraction of the free screen space, 0..1
    public float hudY = 0.01F;

    /** Repairs out-of-range values from a hand-edited file. */
    public void sanitize() {
        if (multiplier < 1 || multiplier > 5) multiplier = 1;
        if (!(guiScale >= 0.75F && guiScale <= 1.5F)) guiScale = 1.0F;
        if (menuPosition < 0 || menuPosition > 2) menuPosition = 1;
        hudX = unit(hudX);
        hudY = unit(hudY);
    }

    public static float unit(float v) {
        return v >= 0F ? Math.min(v, 1F) : 0F; // NaN becomes 0
    }

    public void nextScale() {
        int i = 0;
        while (i < SCALES.length && SCALES[i] <= guiScale) i++;
        guiScale = SCALES[i % SCALES.length];
    }
}
