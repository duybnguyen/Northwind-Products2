package com.pluralsight;

import java.sql.*;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/northwind",
                "root",
                "yearup");

        Statement statement = connection.createStatement();

        String query = "SELECT ProductID, ProductName, UnitPrice, UnitsInStock FROM products";

        ResultSet results = statement.executeQuery(query);

        while (results.next()) {
            int id = results.getInt("ProductID");
            String name = results.getString("ProductName");
            double price = results.getDouble("UnitPrice");
            int stock = results.getInt("UnitsInStock");

            System.out.println("Product Id: " + id);
            System.out.println("Name: " + name);
            System.out.println("Price: " + price);
            System.out.println("Stock: " + stock);
            System.out.println("---------------------------");
        }

        // close connection
        connection.close();
    }
}
