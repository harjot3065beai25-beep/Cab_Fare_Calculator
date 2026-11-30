package com.cabfare.main;

import com.cabfare.model.CabCategory;
import com.cabfare.service.FareCalculator;

public class FareCalculatorTest {

    public static void main(String[] args) {

        FareCalculator calculator = new FareCalculator();

        double fare = calculator.calculateFare(CabCategory.SEDAN, 10, 5);

        System.out.println("Total Fare: Rs. " + fare);
    }
}