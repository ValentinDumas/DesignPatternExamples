package com.craftagents.command;

import com.craftagents.command.commands.garage.GarageDoorUpCommand;
import com.craftagents.command.commands.light.LightOffCommand;
import com.craftagents.command.commands.light.LightOnCommand;
import com.craftagents.command.invokers.SimpleRemoteControl;
import com.craftagents.command.receivers.garage.GarageDoor;
import com.craftagents.command.receivers.light.Light;

public class SimpleRemoteLoader {

    public void executeSimpleRemoteControl() {
        SimpleRemoteControl simpleRemoteControl = new SimpleRemoteControl(); // INVOKER

        Light light = new Light(); // RECEIVER
        LightOnCommand lightOnCommand = new LightOnCommand(light);
        LightOffCommand lightOffCommand = new LightOffCommand(light);

        GarageDoor garageDoor = new GarageDoor();
        GarageDoorUpCommand garageDoorUpCommand = new GarageDoorUpCommand(garageDoor);

        // Call command 1
        simpleRemoteControl.setCommand(lightOnCommand);
        simpleRemoteControl.buttonWasPressed();

        // Call command 2
        simpleRemoteControl.setCommand(lightOffCommand);
        simpleRemoteControl.buttonWasPressed();

        simpleRemoteControl.setCommand(garageDoorUpCommand);
        simpleRemoteControl.buttonWasPressed();
    }
}
