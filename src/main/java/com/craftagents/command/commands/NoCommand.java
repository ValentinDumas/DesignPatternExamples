package com.craftagents.command.commands;

public class NoCommand implements Command {
    @Override
    public void execute() {
        System.out.println("...");
    }

    @Override
    public void undo() {
        System.out.println("...");
    }
}
