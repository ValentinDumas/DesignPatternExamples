package com.craftagents.command.commands.ceilingfan;

import com.craftagents.command.commands.Command;
import com.craftagents.command.receivers.ceilingfan.CeilingFan;

public class CeilingFanOffCommand implements Command {

    CeilingFan ceilingFan;

    public CeilingFanOffCommand(CeilingFan ceilingFan) {
        this.ceilingFan = ceilingFan;
    }

    @Override
    public void execute() {
        ceilingFan.off();
    }

    @Override
    public void undo() {
        ceilingFan.on();
    }
}
