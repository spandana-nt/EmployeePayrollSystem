
package model;

import java.math.BigDecimal;

public abstract class Employee {

    protected String employeeId;
    protected String name;
    protected String department;
    protected String designation;
    protected String employmentStatus;

    public Employee(String employeeId, String name,
                    String department, String designation) {

        if (employeeId == null || employeeId.isBlank()
                || name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "Employee ID and name are required."
            );
        }

        if (department == null || department.isBlank()
                || designation == null || designation.isBlank()) {
            throw new IllegalArgumentException(
                "Department and designation are required."
            );
        }

        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.employmentStatus = "Active";
    }

    public abstract BigDecimal calculateGrossSalary();

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public String getEmploymentStatus() {
        return employmentStatus;
    }

    public void setEmploymentStatus(String employmentStatus) {

        if (employmentStatus == null ||
                (!employmentStatus.equalsIgnoreCase("Active")
                && !employmentStatus.equalsIgnoreCase("Inactive"))) {

            throw new IllegalArgumentException(
                "Status must be Active or Inactive."
            );
        }

        this.employmentStatus =
            employmentStatus.substring(0, 1).toUpperCase()
            + employmentStatus.substring(1).toLowerCase();
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Designation: " + designation);
        System.out.println("Employment Status: " + employmentStatus);
    }
}
