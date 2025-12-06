public class AttendanceRecord {

    int empId;
    String date; // in format YYYY-MM-DD
    double hoursWorked;

    public AttendanceRecord(int empId, String date, double hoursWorked) {
        this.empId = empId;
        this.date = date;
        this.hoursWorked = hoursWorked;
    }
}
