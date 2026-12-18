package models;

import database.DatabaseConnection;
import database.DatabaseInitializer;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * @author CSCC 20 class of 2026-2027
 * @version 4.1
 */
public class Payroll {

    static final double FULL_TIME_HOURS = 176;  // 22 days x 8 hours

    static final Map<String, double[]> RATES = Map.of(
            "Manager",     new double[]{35000, 180},
            "Accountant",  new double[]{25000, 130},
            "HR Officer",  new double[]{20000, 110},
            "IT Staff",    new double[]{22000, 120},
            "Clerk",       new double[]{15000,  75});

    public static void main(String[] args) {
        String line = "-".repeat(120);

        System.out.println("PAYROLL");
        System.out.println(line);
        System.out.println(row("ID", "Name", "Department", "Role", "Type", "Hours", "Absent",
                "Deduction", "Monthly Pay", "Hourly Pay"));
        System.out.println(line);

        double totalMonthly = 0;
        double totalHourly = 0;

        // Department -> list of {id, name, role}, used for the second table
        Map<String, List<String[]>> roster = new LinkedHashMap<>();

        try (Connection conn = DatabaseConnection.getConnection()) {

            for (String dept : DatabaseInitializer.PAYROLL_DEPARTMENTS) {
                String sql = "SELECT * FROM " + DatabaseInitializer.payrollTableName(dept)
                        + " ORDER BY employee_number";

                try (Statement stmt = conn.createStatement();
                     ResultSet rs = stmt.executeQuery(sql)) {

                    while (rs.next()) {
                        String id = rs.getString("employee_number");
                        String name = rs.getString("last_name") + ", " + rs.getString("first_name");
                        String position = rs.getString("position");
                        String type = rs.getString("pay_type");
                        double worked = rs.getDouble("hours_worked");
                        double absent = rs.getDouble("days_absent");
                        double[] rate = RATES.get(position);

                        String deduction = "0.0";
                        String monthlyPay = "";
                        String hourlyPay = "";

                        if (type.equals("Monthly")) {
                            double salary = rate[0];
                            double missed = Math.max(0, FULL_TIME_HOURS - worked - absent * 8);
                            double cut = missed * (salary / FULL_TIME_HOURS) + absent * (salary / 22);
                            double pay = salary - cut;
                            totalMonthly += pay;
                            deduction = money(cut);
                            monthlyPay = money(pay);
                        } else {
                            double pay = rate[1] * worked;
                            totalHourly += pay;
                            hourlyPay = money(pay);
                        }

                        System.out.println(row(id, name, dept, position, type,
                                String.valueOf(worked), String.valueOf(absent),
                                deduction, monthlyPay, hourlyPay));

                        roster.computeIfAbsent(dept, k -> new ArrayList<>())
                                .add(new String[]{id, name, position});
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Payroll error: " + e.getMessage());
            return;
        }

        System.out.println(line);
        System.out.println(row("TOTAL", "", "", "", "", "", "", "",
                money(totalMonthly), money(totalHourly)));
        System.out.println();
        System.out.println("Overall total pay: " + money(totalMonthly + totalHourly));

       
        System.out.println();
        System.out.println("DEPARTMENTS");
        System.out.println(line);
        System.out.println(pad("Department", 14) + pad("ID", 8) + pad("Name", 22) + "Role");
        System.out.println(line);

        for (Map.Entry<String, List<String[]>> entry : roster.entrySet()) {
            for (String[] emp : entry.getValue()) {
                System.out.println(pad(entry.getKey(), 14) + pad(emp[0], 8)
                        + pad(emp[1], 22) + emp[2]);
            }
            System.out.println();
        }
    }

    static String row(String id, String name, String dept, String role, String type,
                      String hours, String absent, String deduction,
                      String monthlyPay, String hourlyPay) {
        return pad(id, 8) + pad(name, 22) + pad(dept, 12) + pad(role, 14)
                + pad(type, 10) + pad(hours, 8) + pad(absent, 9) + pad(deduction, 12)
                + pad(monthlyPay, 14) + hourlyPay;
    }

    static String pad(String text, int width) {
        return text + " ".repeat(Math.max(0, width - text.length()));
    }

    static String money(double value) {
        return String.valueOf(Math.round(value * 100) / 100.0);
    }
}