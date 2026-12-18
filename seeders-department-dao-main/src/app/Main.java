package app;

import models.Payroll;

import java.sql.Connection;
import java.sql.SQLException;
import database.DatabaseConnection;
import database.DatabaseInitializer;
import seeders.DatabaseSeeder;

public class Main {

    public static void main(String[] args) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            DatabaseInitializer.initialize(conn);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        new DatabaseSeeder().run();

        System.out.println();
        Payroll.main(args);
    }
}