public class PayrollCalculator {

    // Assuming 160 hours = standard month (8 hours * 20 days)
    private static final double BASE_MONTHLY_HOURS = 160.0;
    private static final double OVERTIME_MULTIPLIER = 1.5;

    public static double calculateOvertimeHours(double totalHours) {
        if (totalHours > BASE_MONTHLY_HOURS) {
            return totalHours - BASE_MONTHLY_HOURS;
        }
        return 0.0;
    }

    public static double calculateSalary(double totalHours, double hourlyRate) {
        double overtimeHours = calculateOvertimeHours(totalHours);
        double regularHours = totalHours - overtimeHours;

        if (regularHours < 0) regularHours = 0;

        double regularPay = regularHours * hourlyRate;
        double overtimePay = overtimeHours * hourlyRate * OVERTIME_MULTIPLIER;

        return regularPay + overtimePay;
    }
}
