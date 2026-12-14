package net.thenextlvl.commander.command;

import com.mojang.brigadier.tree.LiteralCommandNode;
import net.thenextlvl.commander.CommanderCommons;
import net.thenextlvl.commander.command.brigadier.BrigadierCommand;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class CommanderCommand<S> extends BrigadierCommand<S> {
    private CommanderCommand(final CommanderCommons commons) {
        super(commons, commons.getRootCommand(), "commander.command");
    }

    public static <S> LiteralCommandNode<S> create(final CommanderCommons commons) {
        return new CommanderCommand<S>(commons).create()
                .then(HideCommand.create(commons))
                .then(PermissionCommand.create(commons))
                .then(RegisterCommand.create(commons))
                .then(ReloadCommand.create(commons))
                .then(ResetCommand.create(commons))
                .then(RevealCommand.create(commons))
                .then(SaveCommand.create(commons))
                .then(UnregisterCommand.create(commons))
                .build();
    }
}
