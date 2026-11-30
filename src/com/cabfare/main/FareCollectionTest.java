package com.cabfare.main;

import com.cabfare.dao.FareCollectionDAO;

public class FareCollectionTest {

    public static void main(String[] args) {

        FareCollectionDAO dao = new FareCollectionDAO();

        dao.displayTotalCollection();
        
        
    }
}