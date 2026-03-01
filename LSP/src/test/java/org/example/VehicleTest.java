package org.example;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class VehicleTest {

    @Test
    void petrol_car_should_fuel() {
        PetrolCar petrolCar = new PetrolCar();
        FillingStation station = new FillingStation();

        station.refuel(petrolCar);

        assertThat(petrolCar.fuelTankLevel()).isEqualTo(100);
    }

    @Test
    void electric_car_should_charge() {
        ElectricCar electricCar = new ElectricCar();
        FillingStation station = new FillingStation();

        station.charge(electricCar);

        assertThat(electricCar.batteryLevel()).isEqualTo(100);
    }
}