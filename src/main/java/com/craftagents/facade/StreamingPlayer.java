package com.craftagents.facade;

public class StreamingPlayer {
    public void on() {
        System.out.println("Streaming player: on !");
    }

    public void play(String movie) {
        System.out.println("Streaming player: playing movie :D " + movie);
    }

    public void stop() {
        System.out.println("Streaming player: stop !");
    }

    public void off() {
        System.out.println("Streaming player: off !");
    }
}
