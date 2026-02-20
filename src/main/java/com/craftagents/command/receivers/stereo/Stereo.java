package com.craftagents.command.receivers.stereo;

public class Stereo {

    int volume = 0;

    public void on() {
        System.out.println("Stereo: on");
    }

    public void setCD() {
        System.out.println("Stereo: insert CD");
    }

    public void setVolume(int newVolume) {
        volume = newVolume;
        System.out.println("Stereo: volume set at " + volume);
    }

    public void off() {
        System.out.println("Stereo: off");
    }
}
