package org.example;

public class ElectricCar extends Vehicle implements Chargeable {
    private int batteryLevel;

    @Override
    public void chargeBattery() {
        this.batteryLevel = 100;
    }

    public int batteryLevel() { return batteryLevel; }
}