package com.cabfare.main;

import com.cabfare.dao.ReceiptDAO;

public class ReceiptDBTest {

    public static void main(String[] args) {

        ReceiptDAO dao = new ReceiptDAO();

        dao.generateReceipt("TRP-002");
    }
}