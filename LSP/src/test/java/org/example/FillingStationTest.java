package org.example;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.verify;

class FillingStationTest {

    @Test
    void refuel_any_fuelable_vehicle() {
        FillingStation station = new FillingStation();

        Fuelable fuelableVehicle = Mockito.mock(Fuelable.class);

        station.refuel(fuelableVehicle);

        verify(fuelableVehicle).fillUpWithFuel();
    }

    @Test
    void charge_any_chargeable_vehicle() {
        FillingStation station = new FillingStation();
        Chargeable chargeableVehicle = Mockito.mock(Chargeable.class);

        station.charge(chargeableVehicle);

        verify(chargeableVehicle).chargeBattery();
    }
}