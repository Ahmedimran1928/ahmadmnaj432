package com.cpsx;

import com.cpsx.command.CommandCPS;
import com.cpsx.config.ConfigManager;
import com.cpsx.config.Settings;
import com.cpsx.event.EventHandler;
import com.cpsx.hud.HudRenderer;
import com.cpsx.sim.SimulationManager;
import com.cpsx.tracking.CpsTracker;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(modid = CPSX.MODID, name = "CPS X", version = CPSX.VERSION,
        clientSideOnly = true, acceptedMinecraftVersions = "[1.8.9]")
public class CPSX {
    public static final String MODID = "cpsx";
    public static final String VERSION = "1.0.0";

    private ConfigManager config;
    private final CpsTracker tracker = new CpsTracker();

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        config = new ConfigManager(event.getModConfigurationDirectory());
        config.load();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        HudRenderer hud = new HudRenderer(this);
        EventHandler handler = new EventHandler(this, hud);
        MinecraftForge.EVENT_BUS.register(handler);
        ClientCommandHandler.instance.registerCommand(new CommandCPS(this, handler));
    }

    public Settings settings() { return config.get(); }
    public CpsTracker tracker() { return tracker; }
    public void save() { config.save(); }
    public void reset() { config.reset(); tracker.clear(); }

    public void setEnabled(boolean enabled) {
        settings().enabled = enabled;
        tracker.clear();
        save();
    }

    public void setMultiplier(int multiplier) {
        if (!SimulationManager.isValid(multiplier)) return;
        settings().multiplier = multiplier;
        save();
    }
}
