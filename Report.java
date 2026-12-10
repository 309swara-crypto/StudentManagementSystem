
public class Report {

    private int reportId;
    private Student student;
    private String grade;
    private String remarks;

    public Report() {
    }

    public Report(int reportId, Student student,
                  String grade, String remarks) {

        this.reportId = reportId;
        this.student = student;
        this.grade = grade;
        this.remarks = remarks;
    }

    public int getReportId() {
        return reportId;
    }

    public void setReportId(int reportId) {
        this.reportId = reportId;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    @Override
    public String toString() {

        return "Report ID: " + reportId +
               "\nStudent Name: " + student.getName() +
               "\nRoll No: " + student.getRollno() +
               "\nMarks: " + student.getMarks() +
               "\nGrade: " + grade +
               "\nRemarks: " + remarks;
    }
}
