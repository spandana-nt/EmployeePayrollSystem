
package service;

import model.Employee;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class SalaryService {

    public BigDecimal calculateTax(BigDecimal grossSalary) {

        // Simple 10% sample tax rule
        return grossSalary.multiply(
            new BigDecimal("0.10")
        ).setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calculateAttendancePenalty(
            BigDecimal grossSalary, int absentDays) {

        if (absentDays < 0 || absentDays > 31) {
            throw new IllegalArgumentException(
                "Invalid absent days."
            );
        }

        // Calculate total penalty and round only once
        return grossSalary
            .multiply(BigDecimal.valueOf(absentDays))
            .divide(
                new BigDecimal("30"),
                2,
                RoundingMode.HALF_UP
            );
    }

    public BigDecimal calculateNetSalary(
            Employee employee, int absentDays) {

        BigDecimal gross = employee.calculateGrossSalary();

        BigDecimal tax = calculateTax(gross);

        BigDecimal penalty =
            calculateAttendancePenalty(gross, absentDays);

        return gross.subtract(tax)
                    .subtract(penalty)
                    .setScale(2, RoundingMode.HALF_UP);
    }
}
