package com.cabfare.main;

import com.cabfare.dao.VehicleDAO;
import com.cabfare.model.Vehicle;
import com.cabfare.model.CabCategory;

public class VehicleDBTest {

    public static void main(String[] args) {

        Vehicle vehicle = new Vehicle(
                "VEH-001",
                "PB65-AX-4412",
                "Maruti Dzire",
                CabCategory.SEDAN
        );

        VehicleDAO dao = new VehicleDAO();

        dao.insertVehicle(vehicle);
    }
}