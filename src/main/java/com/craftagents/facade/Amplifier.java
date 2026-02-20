package com.craftagents.facade;

public class Amplifier {
    public void on() {
        System.out.println("Amplifier: on !");
    }

    public void setStreamingPlayer(StreamingPlayer player) {
        System.out.println("Amplifier: playing " + player.toString() + " !");
    }

    public void setSurroundSound() {
        System.out.println("Amplifier: surround sound activated !");
    }

    public void setVolume(int i) {
        System.out.println("Amplifier: volume set " + i + " %");
    }

    public void off() {
        System.out.println("Amplifier: off !");
    }
}
