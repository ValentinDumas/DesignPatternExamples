package com.craftagents.command.commands.ceilingfan;

import com.craftagents.command.commands.Command;
import com.craftagents.command.receivers.ceilingfan.CeilingFan;

public class CeilingFanOnCommand implements Command {

    CeilingFan ceilingFan;

    public CeilingFanOnCommand(CeilingFan ceilingFan) {
        this.ceilingFan = ceilingFan;
    }

    @Override
    public void execute() {
        ceilingFan.on();
    }

    @Override
    public void undo() {
        ceilingFan.off();
    }
}
