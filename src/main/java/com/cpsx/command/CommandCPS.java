package com.cpsx.command;

import com.cpsx.CPSX;
import com.cpsx.event.EventHandler;
import com.cpsx.gui.GuiCpsMain;
import com.cpsx.gui.GuiCpsSettings;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;

import java.util.List;
import java.util.Locale;

public class CommandCPS extends CommandBase {
    private static final String USAGE = "/cps [on|off|1x|2x|3x|4x|5x|settings|reset]";
    private final CPSX mod;
    private final EventHandler events;

    public CommandCPS(CPSX mod, EventHandler events) {
        this.mod = mod;
        this.events = events;
    }

    @Override public String getCommandName() { return "cps"; }
    @Override public String getCommandUsage(ICommandSender sender) { return USAGE; }
    @Override public int getRequiredPermissionLevel() { return 0; }
    @Override public boolean canCommandSenderUseCommand(ICommandSender sender) { return true; }

    @Override
    public void processCommand(ICommandSender sender, String[] args) throws CommandException {
        if (args.length == 0) {
            events.openLater(new GuiCpsMain(mod, events));
            return;
        }
        if (args.length > 1) {
            reply(sender, "\u00a7cToo many arguments. Usage: " + USAGE);
            return;
        }
        String arg = args[0].toLowerCase(Locale.ROOT);
        if (arg.equals("on") || arg.equals("off")) {
            mod.setEnabled(arg.equals("on"));
            reply(sender, "CPS monitoring " + arg.toUpperCase(Locale.ROOT) + ".");
        } else if (arg.matches("[1-5]x")) {
            mod.setMultiplier(arg.charAt(0) - '0');
            reply(sender, "Local simulation multiplier: " + arg.toUpperCase(Locale.ROOT));
        } else if (arg.equals("settings")) {
            events.openLater(new GuiCpsSettings(mod, events));
        } else if (arg.equals("reset")) {
            mod.reset();
            reply(sender, "Settings reset to defaults.");
        } else {
            reply(sender, "\u00a7cUnknown option '" + args[0] + "'. Usage: " + USAGE);
        }
    }

    private void reply(ICommandSender sender, String message) {
        sender.addChatMessage(new ChatComponentText("\u00a74[CPS X] \u00a7f" + message));
    }

    @Override
    public List<String> addTabCompletionOptions(ICommandSender sender, String[] args, BlockPos pos) {
        return args.length == 1 ? getListOfStringsMatchingLastWord(args,
                "on", "off", "1x", "2x", "3x", "4x", "5x", "settings", "reset") : null;
    }
}
