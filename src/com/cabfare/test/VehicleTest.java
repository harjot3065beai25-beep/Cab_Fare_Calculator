package com.cabfare.main;

import com.cabfare.model.Vehicle;
import com.cabfare.model.CabCategory;

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle(
            "VEH-001",
            "PB65-AX-4412",
            "Maruti Dzire",
            CabCategory.SEDAN
        );

        v1.displayVehicle();
    }
}