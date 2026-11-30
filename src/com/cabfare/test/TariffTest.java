package com.cabfare.main;

import com.cabfare.config.TariffConfig;
import com.cabfare.model.CabCategory;

public class TariffTest {

    public static void main(String[] args) {

        TariffConfig tariff =
                TariffConfig.getTariff(CabCategory.SEDAN);

        System.out.println("Base Fare: " + tariff.getBaseFare());
        System.out.println("Rate Per KM: " + tariff.getRatePerKm());
        System.out.println("Waiting Rate: " + tariff.getWaitingRate());
    }
}