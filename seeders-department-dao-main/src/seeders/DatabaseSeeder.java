package seeders;

import database.DatabaseConnection;
import database.DatabaseInitializer;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Runs all seeders, in order.
 *
 * Usage (for example in Main.java):
 *     new DatabaseSeeder().run();
 */
public class DatabaseSeeder {

    public void run() {

        // The order matters: departments first, then the personnel that belong to them.
        Seeder[] seeders = {
            new DepartmentSeeder(),
            new PersonnelSeeder(),
            new PayrollSeeder()
        };

        try (Connection conn = DatabaseConnection.getConnection()) {

            // Make sure the tables exist before inserting into them
            DatabaseInitializer.initialize(conn);

            // Treat all seeders as ONE unit: either everything is inserted, or nothing is
            conn.setAutoCommit(false);

            try {
                for (Seeder seeder : seeders) {
                    seeder.run(conn);
                }

                conn.commit();
                System.out.println("Database seeding complete.");

            } catch (SQLException e) {
                conn.rollback();
                System.out.println("Seeding failed, changes rolled back: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
