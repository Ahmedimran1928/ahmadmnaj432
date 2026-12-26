package com.cpsx.gui;

import com.cpsx.CPSX;
import com.cpsx.config.Settings;
import com.cpsx.event.EventHandler;
import com.cpsx.sim.SimulationManager;
import com.cpsx.tracking.CpsTracker;
import com.cpsx.util.RenderUtil;
import net.minecraft.client.gui.GuiButton;

import java.io.IOException;

public class GuiCpsMain extends GuiPanel {
    private boolean confirmReset;

    public GuiCpsMain(CPSX mod, EventHandler events) { super(mod, events); }

    @Override
    protected void build() {
        Settings s = mod.settings();
        for (int i = 1; i <= 5; i++) {
            button(i, 10 + (i - 1) * 41, 70, 36, i + "X").selected = s.multiplier == i;
        }
        button(10, 10, 132, 98, s.enabled ? "Disable" : "Enable");
        button(11, 112, 132, 98, "More Settings");
        button(12, 10, 154, 98, confirmReset ? "\u00a7cClick to confirm" : "Reset Settings");
        button(13, 112, 154, 98, "Close Menu");
    }

    @Override
    protected void drawContent(int mouseX, int mouseY) {
        Settings s = mod.settings();
        int cps = mod.tracker().cps(CpsTracker.now());
        title("\u00a7lCPS X");
        drawString(fontRendererObj, "Current CPS: " + (s.enabled ? cps : "OFF"),
                left + 10, top + 28, RenderUtil.WHITE);
        drawString(fontRendererObj, "Selected: " + s.multiplier + "X    Simulated: "
                        + (s.enabled ? SimulationManager.simulate(cps, s.multiplier) : 0),
                left + 10, top + 41, RenderUtil.WHITE);
        drawString(fontRendererObj, "CPS Multiplier (local only)",
                left + 10, top + 58, RenderUtil.GREY);
        RenderUtil.rounded(left + 10, top + 94, W - 20, 32, 0xFF23090C);
        drawCenteredString(fontRendererObj, "Test pad: click here",
                left + W / 2, top + 106, RenderUtil.GREY);
        drawCenteredString(fontRendererObj, "Simulation never sends clicks",
                left + W / 2, top + 186, RenderUtil.GREY);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int button) throws IOException {
        int x = panelX(mouseX);
        int y = panelY(mouseY);
        if (button == 0 && mod.settings().enabled
                && x >= 10 && x < W - 10 && y >= 94 && y < 126) {
            mod.tracker().click(CpsTracker.now());
        }
        super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    protected void actionPerformed(GuiButton b) {
        if (b.id == 12 && !confirmReset) {
            confirmReset = true;
        } else {
            if (b.id >= 1 && b.id <= 5) mod.setMultiplier(b.id);
            else if (b.id == 10) mod.setEnabled(!mod.settings().enabled);
            else if (b.id == 12) mod.reset();
            confirmReset = false;
        }
        if (b.id == 11) mc.displayGuiScreen(new GuiCpsSettings(mod, events));
        else if (b.id == 13) mc.displayGuiScreen(null);
        else initGui();
    }
}
