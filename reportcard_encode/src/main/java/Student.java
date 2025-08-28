import java.util.List;

public class Student {
    private String studentName;
    private String studentId;
    private List<Subject> subjects;

    public Student(String studentName, String studentId, List<Subject> subjects) {
        this.studentName = studentName;
        this.studentId = studentId;
        this.subjects = subjects;
    }

    public Student() {}

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects;
    }
    @Override
    public String toString() {
        return "Student{" +
                "studentName='" + studentName + '\'' +
                ", studentId='" + studentId + '\'' +
                ", subjects=" + subjects +
                '}';
    }
}
