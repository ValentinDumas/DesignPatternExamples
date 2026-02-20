package com.craftagents.command.commands.light;

import com.craftagents.command.commands.Command;
import com.craftagents.command.receivers.light.Light;

public class LightOnCommand implements Command {

    Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.on();
    }

    @Override
    public void undo() {
        light.off();
    }
}
