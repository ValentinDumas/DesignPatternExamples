package com.craftagents.command;

import com.craftagents.command.commands.Command;
import com.craftagents.command.commands.MacroCommand;
import com.craftagents.command.commands.light.LightOffCommand;
import com.craftagents.command.commands.light.LightOnCommand;
import com.craftagents.command.commands.stereo.StereoOffCommand;
import com.craftagents.command.commands.stereo.StereoOnCommand;
import com.craftagents.command.invokers.RemoteControl;
import com.craftagents.command.receivers.light.Light;
import com.craftagents.command.receivers.stereo.Stereo;
import com.craftagents.contract.DesignPattern;

import java.util.List;

public class CommandPattern implements DesignPattern { // CLIENT
    @Override
    public void execute() {
//        SimpleRemoteLoader simpleRemoteLoader = new SimpleRemoteLoader();
//        simpleRemoteLoader.executeSimpleRemoteControl();
//
//        RemoteLoader remoteLoader = new RemoteLoader();
//        remoteLoader.executeRemoteControl();

        RemoteLoaderWithUndo remoteLoaderWithUndo = new RemoteLoaderWithUndo();
        remoteLoaderWithUndo.executeRemoteControl();


        // MACRO LOADER

        Light light = new Light();
        Stereo stereo = new Stereo();
        LightOnCommand lightOn = new LightOnCommand(light);
        StereoOnCommand stereoOn = new StereoOnCommand(stereo);
        LightOffCommand lightOff = new LightOffCommand(light);
        StereoOffCommand stereoOff = new StereoOffCommand(stereo);

        List<Command> partyOn = List.of(lightOn, stereoOn);
        List<Command> partyOff = List.of(lightOff, stereoOff);

        MacroCommand partyOnMacro = new MacroCommand(partyOn);
        MacroCommand partyOffMacro = new MacroCommand(partyOff);

        RemoteControl remoteControl = new RemoteControl();
        remoteControl.setCommand(0, partyOnMacro, partyOffMacro);
        remoteControl.onButtonWasPushed(0);
        remoteControl.offButtonWasPushed(0);
    }
}
