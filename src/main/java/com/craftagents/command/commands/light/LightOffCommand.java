package com.craftagents.command.commands.light;

import com.craftagents.command.commands.Command;
import com.craftagents.command.receivers.light.Light;

public class LightOffCommand implements Command {

    Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.off();
    }

    @Override
    public void undo() {
        light.on();
    }
}
