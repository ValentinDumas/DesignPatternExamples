package com.craftagents.command;

import com.craftagents.command.commands.ceilingfan.CeilingFanOffCommand;
import com.craftagents.command.commands.ceilingfan.CeilingFanOnCommand;
import com.craftagents.command.commands.garage.GarageDoorDownCommand;
import com.craftagents.command.commands.garage.GarageDoorUpCommand;
import com.craftagents.command.commands.light.LightOffCommand;
import com.craftagents.command.commands.light.LightOnCommand;
import com.craftagents.command.commands.stereo.StereoOffCommand;
import com.craftagents.command.commands.stereo.StereoOnCommand;
import com.craftagents.command.invokers.RemoteControlWithUndo;
import com.craftagents.command.receivers.ceilingfan.CeilingFan;
import com.craftagents.command.receivers.garage.GarageDoor;
import com.craftagents.command.receivers.light.Light;
import com.craftagents.command.receivers.stereo.Stereo;

public class RemoteLoaderWithUndo {

    public void executeRemoteControl() {
        RemoteControlWithUndo remoteControlWithUndo = new RemoteControlWithUndo();

        Light livingRoomLight = new Light(); // RECEIVER
        Light kitchenLight = new Light();
        CeilingFan ceilingFan = new CeilingFan();
        GarageDoor garageDoor = new GarageDoor();
        Stereo stereo = new Stereo();

        LightOnCommand livingRoomLightOn = new LightOnCommand(livingRoomLight);
        LightOffCommand livingRoomLightOff = new LightOffCommand(livingRoomLight);
        LightOnCommand kitchenLightOn = new LightOnCommand(kitchenLight);
        LightOffCommand kitchenLightOff = new LightOffCommand(kitchenLight);
        CeilingFanOnCommand ceilingFanOn = new CeilingFanOnCommand(ceilingFan);
        CeilingFanOffCommand ceilingFanOff = new CeilingFanOffCommand(ceilingFan);
        GarageDoorUpCommand garageDoorUp = new GarageDoorUpCommand(garageDoor);
        GarageDoorDownCommand garageDoorDown = new GarageDoorDownCommand(garageDoor);
        StereoOnCommand stereoOn = new StereoOnCommand(stereo);
        StereoOffCommand stereoOff = new StereoOffCommand(stereo);

        remoteControlWithUndo.setCommand(0, livingRoomLightOn, livingRoomLightOff);
        remoteControlWithUndo.setCommand(1, kitchenLightOn, kitchenLightOff);
        remoteControlWithUndo.setCommand(2, ceilingFanOn, ceilingFanOff);
        remoteControlWithUndo.setCommand(3, stereoOn, stereoOff);
        remoteControlWithUndo.setCommand(4, garageDoorUp, garageDoorDown);

        // System.out.println(remoteControl); // calls toString() method

        remoteControlWithUndo.onButtonWasPushed(0);
        remoteControlWithUndo.offButtonWasPushed(0);

        System.out.println(remoteControlWithUndo);

        remoteControlWithUndo.undoButtonWasPushed();

        System.out.println(remoteControlWithUndo);
    }
}
