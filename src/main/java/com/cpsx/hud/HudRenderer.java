package com.cpsx.hud;

import com.cpsx.CPSX;
import com.cpsx.config.Settings;
import com.cpsx.sim.SimulationManager;
import com.cpsx.tracking.CpsTracker;
import com.cpsx.util.RenderUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;

import java.util.ArrayList;
import java.util.List;

public class HudRenderer {
    public static final int WIDTH = 112;
    private final CPSX mod;

    public HudRenderer(CPSX mod) { this.mod = mod; }

    private List<String> lines() {
        Settings s = mod.settings();
        List<String> lines = new ArrayList<String>(5);
        lines.add("\u00a7c\u00a7lCPS X");
        lines.add("Status: " + (s.enabled ? "\u00a7aON" : "\u00a7cOFF"));
        if (s.showMultiplier) lines.add("Multiplier: \u00a7c" + s.multiplier + "X");
        if (s.enabled && s.showCounter) {
            int cps = mod.tracker().cps(CpsTracker.now());
            lines.add("CPS: " + cps);
            lines.add("Simulated: \u00a7c" + SimulationManager.simulate(cps, s.multiplier));
        }
        return lines;
    }

    public int height() { return lines().size() * 11 + 7; }

    /** Draws at the given top-left corner, in unscaled HUD units times the GUI scale. */
    public void draw(int x, int y) {
        List<String> lines = lines();
        float scale = mod.settings().guiScale;
        GlStateManager.pushMatrix();
        GlStateManager.translate(x, y, 0F);
        GlStateManager.scale(scale, scale, 1F);
        RenderUtil.rounded(0, 0, WIDTH, lines.size() * 11 + 7, 0xB00B0B0D);
        RenderUtil.rounded(0, 0, 4, lines.size() * 11 + 7, RenderUtil.RED);
        for (int i = 0; i < lines.size(); i++) {
            Minecraft.getMinecraft().fontRendererObj
                    .drawStringWithShadow(lines.get(i), 9, 5 + i * 11, RenderUtil.WHITE);
        }
        GlStateManager.popMatrix();
    }

    public int x(int screenWidth) {
        return (int) (mod.settings().hudX * freeX(screenWidth));
    }

    public int y(int screenHeight) {
        return (int) (mod.settings().hudY * freeY(screenHeight));
    }

    public int freeX(int screenWidth) {
        return Math.max(1, screenWidth - (int) (WIDTH * mod.settings().guiScale));
    }

    public int freeY(int screenHeight) {
        return Math.max(1, screenHeight - (int) (height() * mod.settings().guiScale));
    }
}
