package com.cpsx.gui;

import com.cpsx.util.RenderUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;

public class FlatButton extends GuiButton {
    public boolean selected;
    private final boolean animate;
    private float fade;
    private long last = System.nanoTime();

    public FlatButton(int id, int x, int y, int w, int h, String text, boolean animate) {
        super(id, x, y, w, h, text);
        this.animate = animate;
    }

    @Override
    public void drawButton(Minecraft mc, int mouseX, int mouseY) {
        if (!visible) return;
        hovered = mouseX >= xPosition && mouseY >= yPosition
                && mouseX < xPosition + width && mouseY < yPosition + height;
        long now = System.nanoTime();
        float step = animate ? (now - last) / 150000000F : 1F;
        last = now;
        fade = hovered ? Math.min(1F, fade + step) : Math.max(0F, fade - step);
        int fill = selected ? RenderUtil.RED
                : RenderUtil.blend(RenderUtil.BUTTON, 0xFF5A1218, fade);
        RenderUtil.rounded(xPosition, yPosition, width, height,
                RenderUtil.blend(0xFF35353C, RenderUtil.RED, fade));
        RenderUtil.rounded(xPosition + 1, yPosition + 1, width - 2, height - 2, fill);
        drawCenteredString(mc.fontRendererObj, displayString,
                xPosition + width / 2, yPosition + (height - 8) / 2, RenderUtil.WHITE);
    }
}
