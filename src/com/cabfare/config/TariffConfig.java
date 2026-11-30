package com.cabfare.config;

import com.cabfare.model.CabCategory;

public class TariffConfig {

    private double baseFare;
    private double ratePerKm;
    private double waitingRate;

    // Constructor
    public TariffConfig(double baseFare, double ratePerKm,
                        double waitingRate) {

        this.baseFare = baseFare;
        this.ratePerKm = ratePerKm;
        this.waitingRate = waitingRate;
    }

    // Getters
    public double getBaseFare() {
        return baseFare;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    public double getWaitingRate() {
        return waitingRate;
    }

    // Get tariff according to cab category
    public static TariffConfig getTariff(CabCategory category) {

        if (category == CabCategory.MINI) {
            return new TariffConfig(50, 12, 2);
        }
        else if (category == CabCategory.SEDAN) {
            return new TariffConfig(80, 15, 2);
        }
        else {
            return new TariffConfig(120, 20, 2);
        }
    }
}