package app;

import models.Department;
import models.Personnel;
import java.time.LocalDate;

import dao.DepartmentDAO;
import dao.PersonnelDAO;

import java.sql.Connection;
import java.sql.SQLException;
import database.DatabaseConnection;
import database.DatabaseInitializer;
import seeders.DatabaseSeeder;   // <-- added

public class Main {

    public static void main(String[] args) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            DatabaseInitializer.initialize(conn);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return;
        }

        new DatabaseSeeder().run();   // <-- added
    }
}