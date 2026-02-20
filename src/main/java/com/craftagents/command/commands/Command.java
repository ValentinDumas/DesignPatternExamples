package com.craftagents.command.commands;

public interface Command {
    void execute();

    void undo(); // mirrors execute() method
}
