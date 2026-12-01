
package model;

import java.math.BigDecimal;

public class HourlyEmployee extends Employee {

    private BigDecimal hourlyRate;
    private int hoursWorked;

    public HourlyEmployee(
            String employeeId,
            String name,
            String department,
            String designation,
            BigDecimal hourlyRate,
            int hoursWorked) {

        super(employeeId, name, department, designation);

        if (hourlyRate == null ||
                hourlyRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                "Hourly rate cannot be negative or null."
            );
        }

        if (hoursWorked < 0 || hoursWorked > 744) {
            throw new IllegalArgumentException(
                "Invalid working hours."
            );
        }

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public BigDecimal calculateGrossSalary() {
        return hourlyRate.multiply(
            BigDecimal.valueOf(hoursWorked)
        );
    }
}
