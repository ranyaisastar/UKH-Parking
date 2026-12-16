package src.config;

import java.sql.Connection;

public class TestConnection {
    public static void main(String[] args) {
        try (Connection c = DatabaseConnection.getConnection()) {
            System.out.println("Connected!");
        } catch (Exception e) {
            System.out.println("Failed: " + e.getMessage());
        }
    }
}