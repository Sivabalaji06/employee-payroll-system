import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AttendanceLoader {

    public static void main(String[] args) {

        String csvFile = "data/attendance.csv";
        String line;

        try {
            Connection con = DBConnection.getConnection();
            if (con == null) {
                System.out.println("DB connection failed");
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(csvFile));
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",");

                int empId = Integer.parseInt(parts[0].trim());
                String date = parts[1].trim();
                double hours = Double.parseDouble(parts[2].trim());

                AttendanceRecord rec = new AttendanceRecord(empId, date, hours);

                String query = "INSERT INTO attendance(emp_id, date, hours_worked) VALUES (?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, rec.empId);
                ps.setString(2, rec.date);
                ps.setDouble(3, rec.hoursWorked);
                ps.executeUpdate();
            }

            br.close();
            System.out.println("Attendance data loaded successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
