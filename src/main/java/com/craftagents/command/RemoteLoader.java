package com.craftagents.command;

import com.craftagents.command.commands.ceilingfan.CeilingFanOffCommand;
import com.craftagents.command.commands.ceilingfan.CeilingFanOnCommand;
import com.craftagents.command.commands.garage.GarageDoorDownCommand;
import com.craftagents.command.commands.garage.GarageDoorUpCommand;
import com.craftagents.command.commands.light.LightOffCommand;
import com.craftagents.command.commands.light.LightOnCommand;
import com.craftagents.command.commands.stereo.StereoOffCommand;
import com.craftagents.command.commands.stereo.StereoOnCommand;
import com.craftagents.command.invokers.RemoteControl;
import com.craftagents.command.receivers.ceilingfan.CeilingFan;
import com.craftagents.command.receivers.garage.GarageDoor;
import com.craftagents.command.receivers.light.Light;
import com.craftagents.command.receivers.stereo.Stereo;

public class RemoteLoader {

    public void executeRemoteControl() {
        RemoteControl remoteControl = new RemoteControl();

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

        remoteControl.setCommand(0, livingRoomLightOn, livingRoomLightOff);
        remoteControl.setCommand(1, kitchenLightOn, kitchenLightOff);
        remoteControl.setCommand(2, ceilingFanOn, ceilingFanOff);
        remoteControl.setCommand(3, stereoOn, stereoOff);
        remoteControl.setCommand(4, garageDoorUp, garageDoorDown);

        // System.out.println(remoteControl); // calls toString() method

        remoteControl.onButtonWasPushed(0);
        remoteControl.offButtonWasPushed(0);
        remoteControl.onButtonWasPushed(1);
        remoteControl.offButtonWasPushed(1);
        remoteControl.onButtonWasPushed(2);
        remoteControl.offButtonWasPushed(2);
        remoteControl.onButtonWasPushed(3);
        remoteControl.offButtonWasPushed(3);
        remoteControl.onButtonWasPushed(4);
        remoteControl.offButtonWasPushed(4);

        remoteControl.onButtonWasPushed(5); // command not configured
        remoteControl.offButtonWasPushed(5); // command not configured
    }
}
