package com.cpsx.event;

import com.cpsx.CPSX;
import com.cpsx.hud.HudRenderer;
import com.cpsx.tracking.CpsTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class EventHandler {
    private final CPSX mod;
    private final HudRenderer hud;
    private GuiScreen pending;

    public EventHandler(CPSX mod, HudRenderer hud) {
        this.mod = mod;
        this.hud = hud;
    }

    public HudRenderer hud() { return hud; }

    /** Chat closes after a command runs, so screens open on the next tick. */
    public void openLater(GuiScreen screen) { pending = screen; }

    @SubscribeEvent
    public void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END && pending != null) {
            GuiScreen screen = pending;
            pending = null;
            Minecraft.getMinecraft().displayGuiScreen(screen);
        }
    }

    /** Reads left-button presses. The event is never cancelled, changed or repeated. */
    @SubscribeEvent
    public void onMouse(MouseEvent event) {
        if (event.button == 0 && event.buttonstate && mod.settings().enabled) {
            mod.tracker().click(CpsTracker.now());
        }
    }

    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Text event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (!mod.settings().hudEnabled || mc.gameSettings.showDebugInfo
                || mc.currentScreen instanceof com.cpsx.gui.GuiHudEditor) return;
        ScaledResolution res = new ScaledResolution(mc);
        hud.draw(hud.x(res.getScaledWidth()), hud.y(res.getScaledHeight()));
    }
}
