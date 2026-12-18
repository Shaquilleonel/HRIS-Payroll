# Human Resource Information System (HRIS) Payroll computation

- CASTILLO
- GOMEZ
- VILLAHERMOSA

## 1. Project Overview

A Java HRIS payroll system using JDBC and SQLite. It integrates the Department and Personnel DAOs with payroll computation.

## 2. DAO Implemented Functions:
DepartmentDAO (using Department class):

1. public boolean insert(Department department)
2. public Department[] getAll()
3. public boolean update(Department department)
4. public boolean delete(int id)

## 3. Seeders Implementation
1. Seeder.java
2. DepartmentSeeder.java
3. PersonnelSeeder.java
4. PayrollSeeder.java
5. DatabaseSeeder.java

## 4. Payroll

Payroll is calculated by Payroll.java and read from one payroll table for each department (payroll_it, payroll_finance, etc.).

DatabaseInitializer creates the tables and PayrollSeeder.java populates them.

Each payroll record contains an employee's number, last and first names, job title, pay basis (Monthly or Hourly), hours worked, and days absent.

## 5. Pay Rates

| Position   | Monthly Salary | Hourly Rate |
|------------|----------------|-------------|
| Manager    | 35,000         | 180         |
| Accountant | 25,000         | 130         |
| HR Officer | 20,000         | 110         |
| IT Staff   | 22,000         | 120         |
| Clerk      | 15,000         | 75          |

## 6. Calculations

For full-time monthly employees, who work 176 hours in a month (22 days x 8 hours):

- Missed hours = 176 - hours worked - (days absent x 8), not less than 0

- Deduction = (missed hours x salary / 176) + (days absent x salary / 22)

- Monthly pay = salary - deduction

For hourly employees, pay is calculated by multiplying the hours worked by the employee's hourly rate.
