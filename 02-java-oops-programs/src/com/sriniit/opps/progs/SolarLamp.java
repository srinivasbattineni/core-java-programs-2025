package com.sriniit.opps.progs;
abstract class EnergyDevice {

    public EnergyDevice() {
        System.out.println("EnergyDevice - Constructor");
    }

    public void activate() {
        System.out.println("Device is now active...");
    }

    public abstract void recharge();
}

public class SolarLamp extends EnergyDevice {

    public SolarLamp() {
        System.out.println("SolarLamp - Constructor");
    }

  //  @Override
    public void recharge() {
        System.out.println("Charging solar panels...");
    }

    public static void main(String[] args) {
        SolarLamp lamp = new SolarLamp();
        lamp.recharge();
        lamp.activate();
    }
}
