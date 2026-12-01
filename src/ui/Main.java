
package ui;

import model.Employee;
import model.FullTimeEmployee;
import model.HourlyEmployee;
import service.SalaryService;
import repository.EmployeeRepository;

import java.math.BigDecimal;
import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        SalaryService salaryService = new SalaryService();
        EmployeeRepository repository = new EmployeeRepository();

        System.out.println("==================================");
        System.out.println("   EMPLOYEE PAYROLL SYSTEM");
        System.out.println("==================================");

        boolean running = true;

        while (running) {

            try {
                System.out.println("\n1. Add Full Time Employee");
                System.out.println("2. Add Hourly Employee");
                System.out.println("3. Search Employee by ID");
                System.out.println("4. Filter by Department");
                System.out.println("5. Filter by Employment Status");
                System.out.println("6. Filter by Designation");
                System.out.println("7. Exit");

                System.out.print("Choose option: ");
                String choice = scanner.nextLine().trim();

                if (choice.equals("7")) {
                    running = false;
                    System.out.println("Thank you!");
                    continue;
                }

                if (choice.equals("3")) {
                    System.out.print("Enter Employee ID: ");
                    String searchId = scanner.nextLine().trim();

                    repository.searchEmployeeById(searchId);
                    continue;
                }

                if (choice.equals("4")) {
                    System.out.print("Enter Department: ");
                    String department = scanner.nextLine().trim();

                    repository.filterByDepartment(department);
                    continue;
                }

                if (choice.equals("5")) {
                    System.out.print("Enter Status (Active/Inactive): ");
                    String status = scanner.nextLine().trim();

                    repository.filterByStatus(status);
                    continue;
                }

                if (choice.equals("6")) {
                    System.out.print("Enter Designation: ");
                    String designation = scanner.nextLine().trim();

                    repository.filterByDesignation(designation);
                    continue;
                }

                if (!choice.equals("1") && !choice.equals("2")) {
                    System.out.println("Invalid option!");
                    continue;
                }

                System.out.print("Employee ID: ");
                String id = scanner.nextLine().trim();

                if (repository.employeeExists(id)) {
                    System.out.println(
                        "Error: Employee ID already exists!"
                    );
                    continue;
                }

                System.out.print("Employee Name: ");
                String name = scanner.nextLine().trim();

                System.out.print("Department: ");
                String department = scanner.nextLine().trim();

                System.out.print("Designation: ");
                String designation = scanner.nextLine().trim();

                Employee employee;

                if (choice.equals("1")) {

                    System.out.print("Monthly Salary: ");

                    BigDecimal salary =
                        new BigDecimal(scanner.nextLine().trim());

                    employee = new FullTimeEmployee(
                        id, name, department, designation, salary
                    );

                } else {

                    System.out.print("Hourly Rate: ");

                    BigDecimal rate =
                        new BigDecimal(scanner.nextLine().trim());

                    System.out.print("Hours Worked: ");

                    int hours =
                        Integer.parseInt(scanner.nextLine().trim());

                    employee = new HourlyEmployee(
                        id, name, department, designation, rate, hours
                    );
                }

                System.out.print(
                    "Employment Status (Active/Inactive): "
                );

                String status = scanner.nextLine().trim();

                employee.setEmploymentStatus(status);

                System.out.print("Absent Days: ");

                int absentDays =
                    Integer.parseInt(scanner.nextLine().trim());

                BigDecimal gross =
                    employee.calculateGrossSalary();

                BigDecimal tax =
                    salaryService.calculateTax(gross);

                BigDecimal penalty =
                    salaryService.calculateAttendancePenalty(
                        gross, absentDays
                    );

                BigDecimal net =
                    salaryService.calculateNetSalary(
                        employee, absentDays
                    );

                System.out.println("\n========== PAYROLL RESULT ==========");

                employee.displayDetails();

                System.out.println("Gross Salary: Rs. " + gross);
                System.out.println("Tax (10%): Rs. " + tax);
                System.out.println("Attendance Penalty: Rs. " + penalty);
                System.out.println("Net Salary: Rs. " + net);

                System.out.println("====================================");

                repository.saveEmployee(employee);

            } catch (NumberFormatException e) {

                System.out.println(
                    "Error: Please enter valid numeric values."
                );

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (IOException e) {

                System.out.println(
                    "File storage error: " + e.getMessage()
                );
            }
        }

        scanner.close();
    }
}
