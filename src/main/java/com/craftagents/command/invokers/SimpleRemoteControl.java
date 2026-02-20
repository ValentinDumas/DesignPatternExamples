package com.craftagents.command.invokers;

import com.craftagents.command.commands.Command;

public class SimpleRemoteControl {

    Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void buttonWasPressed() {
        command.execute();
    }
}
