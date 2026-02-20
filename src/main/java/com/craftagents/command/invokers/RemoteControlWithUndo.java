package com.craftagents.command.invokers;

import com.craftagents.command.commands.Command;
import com.craftagents.command.commands.NoCommand;

public class RemoteControlWithUndo {
    final int MAX_SLOTS = 7;

    Command[] onCommands = new Command[MAX_SLOTS];
    Command[] offCommands = new Command[MAX_SLOTS];

    Command undoCommand = new NoCommand();

    public RemoteControlWithUndo() {
        Command noCommand = new NoCommand();
        for (int slot = 0; slot < MAX_SLOTS; slot++) {
            onCommands[slot] = noCommand;
            offCommands[slot] = noCommand;
        }
    }

    public void setCommand(int slot, Command onCommand, Command offCommand) {
        onCommands[slot] = onCommand;
        offCommands[slot] = offCommand;
    }

    public void onButtonWasPushed(int slot) {
        onCommands[slot].execute();
        undoCommand = onCommands[slot];
    }

    public void offButtonWasPushed(int slot) {
        offCommands[slot].execute();
        undoCommand = offCommands[slot];
    }

    public String toString() {
        StringBuffer stringBuff = new StringBuffer();
        stringBuff.append("\n------ Remote Control -------\n");
        for (int i = 0; i < onCommands.length; i++) {
            stringBuff.append("[slot " + i + "] " + onCommands[i].getClass().getName()
                    + " " + offCommands[i].getClass().getName() + "\n");
        }
        stringBuff.append("[undo command] " + undoCommand.getClass().getName() + "\n");
        return stringBuff.toString();
    }

    public void undoButtonWasPushed() {
        undoCommand.undo();
    }
}
