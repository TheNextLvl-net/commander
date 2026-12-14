package net.thenextlvl.commander.paper;

import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import net.thenextlvl.binder.StaticBinder;
import net.thenextlvl.commander.CommandFinder;
import net.thenextlvl.commander.CommandRegistry;
import net.thenextlvl.commander.CommanderCommons;
import net.thenextlvl.commander.PermissionOverride;
import net.thenextlvl.commander.access.BrigadierAccess;
import net.thenextlvl.commander.paper.access.PaperBrigadierAccess;
import net.thenextlvl.commander.paper.implementation.PaperCommandFinder;
import net.thenextlvl.commander.paper.implementation.PaperCommandRegistry;
import net.thenextlvl.commander.paper.implementation.PaperPermissionOverride;
import org.bukkit.Server;
import org.bukkit.command.Command;
import org.bukkit.entity.Player;
import org.bukkit.permissions.Permission;
import org.jspecify.annotations.NullMarked;

import java.util.stream.Stream;

@NullMarked
public class PaperCommander extends CommanderCommons {
    private final PaperBrigadierAccess brigadierAccess = new PaperBrigadierAccess();

    private final PaperCommandFinder commandFinder;
    private final PaperCommandRegistry commandRegistry;
    private final PaperPermissionOverride permissionOverride;

    private final CommanderPlugin plugin;

    public PaperCommander(final CommanderPlugin plugin) {
        super(plugin.getDataPath());
        this.plugin = plugin;
        this.commandFinder = new PaperCommandFinder(this);
        this.commandRegistry = new PaperCommandRegistry(this);
        this.permissionOverride = new PaperPermissionOverride(this);
        StaticBinder.getInstance(CommandFinder.class.getClassLoader()).bind(CommandFinder.class, commandFinder);
        StaticBinder.getInstance(CommandRegistry.class.getClassLoader()).bind(CommandRegistry.class, commandRegistry);
        StaticBinder.getInstance(PermissionOverride.class.getClassLoader()).bind(PermissionOverride.class, permissionOverride);
    }

    public CommanderPlugin getPlugin() {
        return plugin;
    }

    public Server getServer() {
        return plugin.getServer();
    }

    @Override
    public ComponentLogger logger() {
        return plugin.getComponentLogger();
    }

    @Override
    @SuppressWarnings("unchecked")
    public <S> BrigadierAccess<S> brigadierAccess() {
        return (BrigadierAccess<S>) brigadierAccess;
    }

    @Override
    public String getRootCommand() {
        return "command";
    }

    @Override
    public Stream<String> getKnownCommands() {
        return plugin.getServer().getCommandMap().getKnownCommands().values().stream()
                .map(Command::getLabel);
    }

    @Override
    public Stream<String> getKnownPermissions() {
        return plugin.getServer().getPluginManager().getPermissions().stream()
                .map(Permission::getName);
    }

    @Override
    public void updateCommands() {
        plugin.getServer().getOnlinePlayers().forEach(Player::updateCommands);
    }

    @Override
    public PaperCommandFinder commandFinder() {
        return commandFinder;
    }

    @Override
    public PaperCommandRegistry commandRegistry() {
        return commandRegistry;
    }

    @Override
    public PaperPermissionOverride permissionOverride() {
        return permissionOverride;
    }
}
