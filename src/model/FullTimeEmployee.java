
package model;

import java.math.BigDecimal;

public class FullTimeEmployee extends Employee {

    private BigDecimal monthlySalary;

    public FullTimeEmployee(
            String employeeId,
            String name,
            String department,
            String designation,
            BigDecimal monthlySalary) {

        super(employeeId, name, department, designation);

        if (monthlySalary == null ||
                monthlySalary.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Salary cannot be negative or null."
            );
        }

        this.monthlySalary = monthlySalary;
    }

    @Override
    public BigDecimal calculateGrossSalary() {
        return monthlySalary;
    }
}
