package seeders;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Fills the personnel table with dummy employees.
 *
 * Notes:
 *  - The "department" values must match the names in DepartmentSeeder.
 *  - Dates are stored as text in yyyy-MM-dd format (same as PersonnelDAO).
 *  - is_active: 1 = active, 0 = inactive.
 *  - employee_number is UNIQUE, so INSERT OR IGNORE skips employees that
 *    already exist when the seeder is run again.
 */
public class PersonnelSeeder implements Seeder {

    @Override
    public void run(Connection conn) throws SQLException {

        String sql = """
                INSERT OR IGNORE INTO personnel (
                    employee_number, position, department, hire_date, employment_status,
                    first_name, last_name, middle_name, suffix, prefix, sex, birth_date, civil_status,
                    email, primary_contact_number, secondary_contact_number,
                    address1, address2, city_municipality,
                    sss_number, tin_number, philhealth_number, pagibig_number, government_id_number,
                    emergency_contact_name, emergency_contact_relationship, emergency_contact_number,
                    is_active, last_active_date, notes
                ) VALUES
                (
                    'EMP-001', 'Software Engineer', 'IT', '2021-03-15', 'Full-time',
                    'Juan', 'Dela Cruz', 'Santos', NULL, 'Mr.', 'Male', '1995-06-12', 'Single',
                    'juan.delacruz@example.com', '09171234567', NULL,
                    'Blk 5 Lot 3 Sampaguita St.', 'Carmen', 'Cagayan de Oro City',
                    '33-1234567-1', '123-456-789-000', '12-345678901-2', '1234-5678-9012', 'N01-23-456789',
                    'Maria Dela Cruz', 'Mother', '09181234567',
                    1, NULL, 'Dummy record for testing'
                ),
                (
                    'EMP-002', 'HR Manager', 'HR', '2019-08-01', 'Full-time',
                    'Maria', 'Reyes', 'Lopez', NULL, 'Ms.', 'Female', '1990-02-27', 'Married',
                    'maria.reyes@example.com', '09179876543', '09189876543',
                    '12 Rizal St.', 'Nazareth', 'Cagayan de Oro City',
                    '33-7654321-9', '987-654-321-000', '12-987654321-0', '4321-8765-2109', 'N02-34-567890',
                    'Pedro Reyes', 'Spouse', '09191112222',
                    1, NULL, 'Handles recruitment'
                ),
                (
                    'EMP-003', 'Accountant', 'Finance', '2022-01-10', 'Full-time',
                    'Carlo', 'Mendoza', NULL, 'Jr.', 'Mr.', 'Male', '1998-11-05', 'Single',
                    'carlo.mendoza@example.com', '09205551234', NULL,
                    '45 Velez St.', 'Poblacion', 'Cagayan de Oro City',
                    '33-1112223-4', '111-222-333-000', '12-111222333-4', '1111-2222-3333', NULL,
                    'Elena Mendoza', 'Mother', '09215553456',
                    1, NULL, NULL
                ),
                (
                    'EMP-004', 'Marketing Associate', 'Marketing', '2023-06-20', 'Part-time',
                    'Angela', 'Garcia', 'Villanueva', NULL, 'Ms.', 'Female', '2000-09-18', 'Single',
                    NULL, '09301239876', NULL,
                    '8 Corrales Ave.', 'Gusa', 'Cagayan de Oro City',
                    NULL, '444-555-666-000', NULL, NULL, 'N03-45-678901',
                    'Ramon Garcia', 'Father', '09311234567',
                    1, NULL, 'Part-time while studying'
                ),
                (
                    'EMP-005', 'Operations Supervisor', 'Operations', '2017-04-03', 'Full-time',
                    'Roberto', 'Aquino', 'Cruz', 'Sr.', 'Mr.', 'Male', '1985-12-30', 'Married',
                    'roberto.aquino@example.com', '09451239870', '09451239871',
                    '77 Tiano Brothers St.', 'Macasandig', 'Cagayan de Oro City',
                    '33-9998887-6', '777-888-999-000', '12-777888999-6', '7777-8888-9999', 'N04-56-789012',
                    'Lourdes Aquino', 'Spouse', '09461234560',
                    0, '2024-12-31', 'Resigned (dummy inactive employee)'
                );
                """;

        try (Statement stmt = conn.createStatement()) {
            int rows = stmt.executeUpdate(sql);
            System.out.println("PersonnelSeeder: " + rows + " row(s) inserted.");
        }
    }
}
