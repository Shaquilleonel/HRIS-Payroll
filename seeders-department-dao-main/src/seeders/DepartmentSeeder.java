package seeders;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Fills the department table with dummy departments.
 *
 * INSERT OR IGNORE means: if a department with the same name already exists
 * (department_name is UNIQUE), skip it instead of crashing. This lets you run
 * the seeder many times without getting duplicates or errors.
 */
public class DepartmentSeeder implements Seeder {

    @Override
    public void run(Connection conn) throws SQLException {

        String sql = """
                INSERT OR IGNORE INTO department (department_name, description) VALUES
                    ('IT',         'Information Technology'),
                    ('HR',         'Human Resources'),
                    ('Finance',    'Finance and Accounting'),
                    ('Marketing',  'Marketing and Communications'),
                    ('Operations', 'Day-to-day Operations');
                """;

        try (Statement stmt = conn.createStatement()) {
            int rows = stmt.executeUpdate(sql);
            System.out.println("DepartmentSeeder: " + rows + " row(s) inserted.");
        }
    }
}
