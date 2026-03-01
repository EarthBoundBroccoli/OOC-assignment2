package org.example;

public class PetrolCar extends Vehicle implements Fuelable {
    private int fuelTankLevel;

    @Override
    public void fillUpWithFuel() {
        this.fuelTankLevel = 100;
    }

    public int fuelTankLevel() { return fuelTankLevel; }
}