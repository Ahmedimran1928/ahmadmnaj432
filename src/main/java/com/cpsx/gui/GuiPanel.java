package com.cpsx.gui;

import com.cpsx.CPSX;
import com.cpsx.event.EventHandler;
import com.cpsx.util.RenderUtil;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;

import java.io.IOException;

/** Shared scaled and positioned panel. Layout uses panel units; mouse input is converted. */
public abstract class GuiPanel extends GuiScreen {
    protected static final int W = 220;
    protected static final int H = 208;

    protected final CPSX mod;
    protected final EventHandler events;
    protected int left;
    protected int top;
    private float scale = 1F;

    protected GuiPanel(CPSX mod, EventHandler events) {
        this.mod = mod;
        this.events = events;
    }

    @Override
    public void initGui() {
        buttonList.clear();
        // Shrinks to fit small windows whatever scale was chosen.
        scale = Math.min(mod.settings().guiScale,
                Math.min(width / (W + 8F), height / (H + 8F)));
        int virtualWidth = (int) (width / scale);
        int position = mod.settings().menuPosition;
        left = position == 0 ? 4 : position == 2 ? virtualWidth - W - 4 : (virtualWidth - W) / 2;
        top = ((int) (height / scale) - H) / 2;
        build();
    }

    protected abstract void build();
    protected abstract void drawContent(int mouseX, int mouseY);

    protected FlatButton button(int id, int x, int y, int w, String text) {
        FlatButton b = new FlatButton(id, left + x, top + y, w, 18, text,
                mod.settings().animations);
        buttonList.add(b);
        return b;
    }

    protected void title(String text) {
        drawCenteredString(fontRendererObj, text, left + W / 2, top + 9, RenderUtil.RED);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawRect(0, 0, width, height, 0x90000000);
        int x = (int) (mouseX / scale);
        int y = (int) (mouseY / scale);
        GlStateManager.pushMatrix();
        GlStateManager.scale(scale, scale, 1F);
        RenderUtil.rounded(left - 1, top - 1, W + 2, H + 2, RenderUtil.RED);
        RenderUtil.rounded(left, top, W, H, RenderUtil.BACKGROUND);
        drawContent(x, y);
        super.drawScreen(x, y, partialTicks);
        GlStateManager.popMatrix();
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) throws IOException {
        super.mouseClicked((int) (mouseX / scale), (int) (mouseY / scale), button);
    }

    @Override
    protected void mouseReleased(int mouseX, int mouseY, int state) {
        super.mouseReleased((int) (mouseX / scale), (int) (mouseY / scale), state);
    }

    protected int panelX(int screenX) { return (int) (screenX / scale) - left; }
    protected int panelY(int screenY) { return (int) (screenY / scale) - top; }

    @Override
    public boolean doesGuiPauseGame() { return false; }
}
