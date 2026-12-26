package com.cpsx.gui;

import com.cpsx.CPSX;
import com.cpsx.config.Settings;
import com.cpsx.event.EventHandler;
import net.minecraft.client.gui.GuiButton;

public class GuiCpsSettings extends GuiPanel {
    private static final String[] POSITIONS = {"Left", "Centre", "Right"};
    private boolean confirmReset;

    public GuiCpsSettings(CPSX mod, EventHandler events) { super(mod, events); }

    @Override
    protected void build() {
        Settings s = mod.settings();
        String[] labels = {
                "CPS Display: " + onOff(s.hudEnabled),
                "Show Multiplier: " + onOff(s.showMultiplier),
                "Show CPS Counter: " + onOff(s.showCounter),
                "GUI Scale: " + (int) (s.guiScale * 100) + "%",
                "Menu Position: " + POSITIONS[s.menuPosition],
                "Move HUD (drag)",
                "Animations: " + onOff(s.animations),
                confirmReset ? "\u00a7cClick to confirm" : "Reset All Settings"
        };
        for (int i = 0; i < labels.length; i++) button(i, 10, 24 + i * 20, W - 20, labels[i]);
        button(8, 10, 186, W - 20, "Back to Main Menu");
    }

    private static String onOff(boolean value) { return value ? "ON" : "OFF"; }

    @Override
    protected void drawContent(int mouseX, int mouseY) { title("\u00a7lMore Settings"); }

    @Override
    protected void actionPerformed(GuiButton b) {
        Settings s = mod.settings();
        if (b.id == 5) {
            mc.displayGuiScreen(new GuiHudEditor(mod, events));
            return;
        }
        if (b.id == 8) {
            mc.displayGuiScreen(new GuiCpsMain(mod, events));
            return;
        }
        if (b.id == 7) {
            if (confirmReset) mod.reset();
            confirmReset = !confirmReset;
        } else {
            confirmReset = false;
            if (b.id == 0) s.hudEnabled = !s.hudEnabled;
            else if (b.id == 1) s.showMultiplier = !s.showMultiplier;
            else if (b.id == 2) s.showCounter = !s.showCounter;
            else if (b.id == 3) s.nextScale();
            else if (b.id == 4) s.menuPosition = (s.menuPosition + 1) % 3;
            else if (b.id == 6) s.animations = !s.animations;
            mod.save();
        }
        initGui();
    }
}
