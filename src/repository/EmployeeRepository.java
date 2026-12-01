
package repository;

import model.Employee;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class EmployeeRepository {

    private final Path filePath =
            Path.of("data", "employees.csv");

    private static final String HEADER =
            "EmployeeID,Name,Department,Designation,GrossSalary,EmploymentStatus";

    // Save employee and prevent duplicate IDs
    public void saveEmployee(Employee employee)
            throws IOException {

        Files.createDirectories(filePath.getParent());

        migrateOldFile();

        if (employeeExists(employee.getEmployeeId())) {
            throw new IllegalArgumentException(
                "Employee ID already exists!"
            );
        }

        String data =
            csv(employee.getEmployeeId()) + "," +
            csv(employee.getName()) + "," +
            csv(employee.getDepartment()) + "," +
            csv(employee.getDesignation()) + "," +
            employee.calculateGrossSalary() + "," +
            employee.getEmploymentStatus() + "\n";

        Files.writeString(
            filePath,
            data,
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
        );

        System.out.println("Employee saved successfully!");
    }

    // Convert old CSV format to new format
    private void migrateOldFile() throws IOException {

        if (!Files.exists(filePath)) {
            Files.writeString(filePath, HEADER + "\n");
            return;
        }

        List<String> lines = Files.readAllLines(filePath);

        if (lines.isEmpty()) {
            Files.writeString(filePath, HEADER + "\n");
            return;
        }

        if (lines.get(0).contains("EmploymentStatus")) {
            return;
        }

        StringBuilder updated = new StringBuilder();
        updated.append(HEADER).append("\n");

        for (int i = 1; i < lines.size(); i++) {

            if (lines.get(i).isBlank()) {
                continue;
            }

            String[] parts = lines.get(i).split(",", -1);

            if (parts.length >= 5) {
                updated.append(lines.get(i));

                if (parts.length == 5) {
                    updated.append(",Active");
                }

                updated.append("\n");
            }
        }

        Files.writeString(filePath, updated.toString());
    }

    // Check duplicate Employee ID
    public boolean employeeExists(String employeeId)
            throws IOException {

        if (!Files.exists(filePath)) {
            return false;
        }

        List<String> lines = Files.readAllLines(filePath);

        for (int i = 1; i < lines.size(); i++) {

            String[] d = lines.get(i).split(",", -1);

            if (d.length >= 5 &&
                    d[0].equalsIgnoreCase(employeeId)) {
                return true;
            }
        }

        return false;
    }

    // Search employee by ID
    public void searchEmployeeById(String employeeId)
            throws IOException {

        if (!Files.exists(filePath)) {
            System.out.println("No employee records found.");
            return;
        }

        List<String> lines = Files.readAllLines(filePath);
        boolean found = false;

        for (int i = 1; i < lines.size(); i++) {

            String[] d = lines.get(i).split(",", -1);

            if (d.length >= 5 &&
                    d[0].equalsIgnoreCase(employeeId)) {

                displayEmployee(d);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Employee not found!");
        }
    }

    // Filter by department
    public void filterByDepartment(String department)
            throws IOException {

        filterEmployees(2, department, "department");
    }

    // Filter by designation
    public void filterByDesignation(String designation)
            throws IOException {

        filterEmployees(3, designation, "designation");
    }

    // Filter by employment status
    public void filterByStatus(String status)
            throws IOException {

        if (status == null ||
                (!status.equalsIgnoreCase("Active")
                && !status.equalsIgnoreCase("Inactive"))) {
            throw new IllegalArgumentException(
                "Status must be Active or Inactive."
            );
        }

        filterEmployees(5, status, "status");
    }

    // Common filter method
    private void filterEmployees(
            int column, String value, String filterName)
            throws IOException {

        if (!Files.exists(filePath)) {
            System.out.println("No employee records found.");
            return;
        }

        List<String> lines = Files.readAllLines(filePath);
        boolean found = false;

        for (int i = 1; i < lines.size(); i++) {

            String[] d = lines.get(i).split(",", -1);

            if (d.length < 5) {
                continue;
            }

            String actualValue;

            if (column == 5) {
                actualValue = d.length >= 6 ? d[5] : "Active";
            } else {
                actualValue = d[column];
            }

            if (actualValue.equalsIgnoreCase(value)) {
                displayEmployee(d);
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                "No employees found for this " + filterName + "."
            );
        }
    }

    // Display employee details
    private void displayEmployee(String[] d) {

        System.out.println("\nEmployee ID: " + d[0]);
        System.out.println("Name: " + d[1]);
        System.out.println("Department: " + d[2]);
        System.out.println("Designation: " + d[3]);
        System.out.println("Gross Salary: Rs. " + d[4]);
        System.out.println("Status: " +
            (d.length >= 6 ? d[5] : "Active"));
    }

    // Escape commas and quotes in CSV values
    private String csv(String value) {

        if (value.contains(",") || value.contains("\"")
                || value.contains("\n")) {

            return "\"" +
                value.replace("\"", "\"\"") +
                "\"";
        }

        return value;
    }
}
