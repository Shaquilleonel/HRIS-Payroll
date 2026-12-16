package seeders;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Base type for all seeders.
 *
 * <p>
 * Every seeder (DepartmentSeeder, PersonnelSeeder, ...) must implement run(),
 * which fills one table with dummy data using the connection it is given.
 * </p>
 */
public interface Seeder {

    void run(Connection conn) throws SQLException;
}
