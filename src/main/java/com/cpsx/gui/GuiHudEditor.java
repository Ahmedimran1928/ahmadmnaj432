package com.cpsx.gui;

import com.cpsx.CPSX;
import com.cpsx.config.Settings;
import com.cpsx.event.EventHandler;
import com.cpsx.hud.HudRenderer;
import com.cpsx.util.RenderUtil;
import net.minecraft.client.gui.GuiScreen;

import java.io.IOException;

public class GuiHudEditor extends GuiScreen {
    private final CPSX mod;
    private final EventHandler events;
    private boolean dragging;
    private int offsetX;
    private int offsetY;

    public GuiHudEditor(CPSX mod, EventHandler events) {
        this.mod = mod;
        this.events = events;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawRect(0, 0, width, height, 0x70000000);
        HudRenderer hud = events.hud();
        hud.draw(hud.x(width), hud.y(height));
        drawCenteredString(fontRendererObj, "Drag the HUD. Press ESC to go back.",
                width / 2, height / 2, RenderUtil.WHITE);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) throws IOException {
        HudRenderer hud = events.hud();
        float scale = mod.settings().guiScale;
        int x = hud.x(width);
        int y = hud.y(height);
        if (button == 0 && mouseX >= x && mouseX < x + HudRenderer.WIDTH * scale
                && mouseY >= y && mouseY < y + hud.height() * scale) {
            dragging = true;
            offsetX = mouseX - x;
            offsetY = mouseY - y;
        }
    }

    @Override
    protected void mouseClickMove(int mouseX, int mouseY, int button, long time) {
        if (!dragging) return;
        Settings s = mod.settings();
        HudRenderer hud = events.hud();
        s.hudX = Settings.unit((mouseX - offsetX) / (float) hud.freeX(width));
        s.hudY = Settings.unit((mouseY - offsetY) / (float) hud.freeY(height));
    }

    @Override
    protected void mouseReleased(int mouseX, int mouseY, int state) { dragging = false; }

    @Override
    protected void keyTyped(char typed, int key) throws IOException {
        if (key == 1) mc.displayGuiScreen(new GuiCpsSettings(mod, events));
    }

    @Override
    public void onGuiClosed() { mod.save(); }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
