public class ReportCard {
    private String overallGrade;
    private Student student;
    private String remarks;

    public ReportCard(String overallGrade, Student student, String remarks) {
        this.overallGrade = overallGrade;
        this.student = student;
        this.remarks = remarks;
    }

    public ReportCard() {}

    public String getOverallGrade() {
        return overallGrade;
    }

    public void setOverallGrade(String overallGrade) {
        this.overallGrade = overallGrade;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
    @Override
    public String toString() {
        return "ReportCard{" +
                "overallGrade='" + overallGrade + '\'' +
                ", student=" + student +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}
