package com.cabfare.main;

import java.sql.Connection;
import com.cabfare.dao.DBConnectionManager;

public class DBTest {

    public static void main(String[] args) {

        Connection con = DBConnectionManager.getConnection();

        if (con != null) {
            System.out.println("JDBC is working!");

            try {
                con.close();
                System.out.println("Connection closed successfully!");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}