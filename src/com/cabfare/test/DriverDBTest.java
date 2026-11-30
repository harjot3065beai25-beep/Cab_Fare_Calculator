package com.cabfare.main;

import com.cabfare.dao.DriverDAO;
import com.cabfare.model.Driver;

public class DriverDBTest {

    public static void main(String[] args) {

        Driver driver = new Driver(
                "DRV-001",
                "Gurpreet Singh",
                "DL123456",
                "9876543210",
                "VEH-001"
        );

        DriverDAO dao = new DriverDAO();

        dao.insertDriver(driver);
    }
}