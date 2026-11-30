package com.cabfare.service;

import com.cabfare.config.TariffConfig;
import com.cabfare.model.CabCategory;

public class FareCalculator {

    public double calculateFare(CabCategory category,
                                double distance,
                                int waitingMinutes) {

        // Get fare rates
        TariffConfig tariff = TariffConfig.getTariff(category);

        // Calculate total fare
        double totalFare = tariff.getBaseFare()
                + (distance * tariff.getRatePerKm())
                + (waitingMinutes * tariff.getWaitingRate());

        return totalFare;
    }
}