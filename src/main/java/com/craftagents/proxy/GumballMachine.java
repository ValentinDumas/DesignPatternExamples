package com.craftagents.proxy;

import com.craftagents.state.states.State;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class GumballMachine extends UnicastRemoteObject implements GumballMachineRemote {

    private static final long serialVersionUID = 2L;
    private State state;
    private String location;
    private int count;

    public GumballMachine(State state, String location, int count) throws RemoteException {
        this.state = state;
        this.location = location;
        this.count = count;
    }

    public State getState() {
        return state;
    }

    public String getLocation() {
        return location;
    }

    public int getCount() {
        return count;
    }
}
