package com.craftagents.facade;

import com.craftagents.contract.DesignPattern;

public class FacadePattern implements DesignPattern {
    @Override
    public void execute() {
        Amplifier amp = new Amplifier();
        Tuner tuner = new Tuner();
        StreamingPlayer player = new StreamingPlayer();
        Projector projector = new Projector();
        Screen screen = new Screen();
        TheaterLights lights = new TheaterLights();
        PopcornPopper popper = new PopcornPopper();

        HomeTheaterFacade homeTheaterFacade = new HomeTheaterFacade(amp, tuner, player, projector, screen, lights, popper);
        homeTheaterFacade.watchMovie("Yo bois, this is DPHF");
        homeTheaterFacade.endMovie();
    }
}
