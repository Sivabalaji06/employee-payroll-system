import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.io.File;
import java.io.FileWriter;

public class PayrollReportGenerator {

    public static void main(String[] args) {

        String outputFile = "reports/payroll_report.csv";

        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("DB connection failed");
                return;
            }

            // Ensure reports directory exists
            File reportsDir = new File("reports");
            if (!reportsDir.exists()) {
                reportsDir.mkdirs();
            }

            String query = """
                SELECT e.id,
                       e.name,
                       e.role,
                       e.hourly_rate,
                       IFNULL(SUM(a.hours_worked), 0) AS total_hours
                FROM employees e
                LEFT JOIN attendance a ON e.id = a.emp_id
                GROUP BY e.id, e.name, e.role, e.hourly_rate
                ORDER BY e.id;
                """;

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            FileWriter writer = new FileWriter(outputFile);
            writer.write("Employee ID,Employee Name,Role,Total Hours,Overtime Hours,Hourly Rate,Total Salary\n");

            while (rs.next()) {
                int empId = rs.getInt("id");
                String name = rs.getString("name");
                String role = rs.getString("role");
                double hourlyRate = rs.getDouble("hourly_rate");
                double totalHours = rs.getDouble("total_hours");

                double overtimeHours = PayrollCalculator.calculateOvertimeHours(totalHours);
                double totalSalary = PayrollCalculator.calculateSalary(totalHours, hourlyRate);

                writer.write(
                    empId + "," +
                    name + "," +
                    role + "," +
                    String.format("%.2f", totalHours) + "," +
                    String.format("%.2f", overtimeHours) + "," +
                    String.format("%.2f", hourlyRate) + "," +
                    String.format("%.2f", totalSalary) + "\n"
                );
            }

            writer.close();
            System.out.println("Payroll report generated → " + outputFile);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
