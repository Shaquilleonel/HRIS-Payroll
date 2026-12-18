package seeders;

import database.DatabaseInitializer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Fills each department's payroll table with its employees.
 */
public class PayrollSeeder implements Seeder {

    // employee number, last name, first name, position, department, pay type, hours worked, days absent
    private static final String[][] ROWS = {
        {"E001", "Reyes",      "Juan",      "Manager",    "IT",         "Monthly", "176", "0"},
        {"E005", "Tan",        "Carlo",     "IT Staff",   "IT",         "Monthly", "152", "1"},
        {"E009", "Bautista",   "Mark",      "IT Staff",   "IT",         "Hourly",   "64", "0"},
        {"E013", "Lopez",      "Carlos",    "IT Staff",   "IT",         "Monthly", "168", "2"},
        {"E002", "Lim",        "Maria",     "Accountant", "Finance",    "Monthly", "170", "1"},
        {"E006", "Mendoza",    "Liza",      "Accountant", "Finance",    "Monthly", "176", "2"},
        {"E011", "Villanueva", "Paolo",     "Clerk",      "Finance",    "Monthly", "170", "1"},
        {"E015", "Torres",     "Ben",       "Accountant", "Finance",    "Hourly",   "80", "0"},
        {"E003", "Garcia",     "Pedro",     "Clerk",      "HR",         "Hourly",   "80", "0"},
        {"E004", "Cruz",       "Ana",       "HR Officer", "HR",         "Hourly",   "72", "0"},
        {"E008", "Dela Cruz",  "Ana Marie", "HR Officer", "HR",         "Monthly", "160", "2"},
        {"E012", "Aquino",     "Bea",       "HR Officer", "HR",         "Hourly",   "80", "0"},
        {"E007", "Ramos",      "Jose",      "Clerk",      "Operations", "Hourly",   "88", "0"},
        {"E014", "Gomez",      "Tina",      "Clerk",      "Operations", "Hourly",   "76", "0"},
        {"E010", "Fernandez",  "Grace",     "Manager",    "Marketing",  "Monthly", "176", "1"},
    };

    @Override
    public void run(Connection conn) throws SQLException {

        int count = 0;

        for (String[] r : ROWS) {
            String sql = "INSERT OR IGNORE INTO " + DatabaseInitializer.payrollTableName(r[4])
                    + " (employee_number, last_name, first_name, position, pay_type, hours_worked, days_absent)"
                    + " VALUES (?, ?, ?, ?, ?, ?, ?)";

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, r[0]);
                stmt.setString(2, r[1]);
                stmt.setString(3, r[2]);
                stmt.setString(4, r[3]);
                stmt.setString(5, r[5]);
                stmt.setDouble(6, Double.parseDouble(r[6]));
                stmt.setDouble(7, Double.parseDouble(r[7]));
                count += stmt.executeUpdate();
            }
        }

        System.out.println("PayrollSeeder: " + count + " row(s) inserted.");
    }
}