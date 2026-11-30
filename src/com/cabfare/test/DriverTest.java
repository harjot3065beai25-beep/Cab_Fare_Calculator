package com.cabfare.main;

import com.cabfare.model.Driver;

public class DriverTest {

    public static void main(String[] args) {

        Driver d1 = new Driver(
            "DRV-001",
            "Gurpreet Singh",
            "DL123456",
            "9876543210",
            "VEH-001"
        );

        d1.displayDriver();

    }
}