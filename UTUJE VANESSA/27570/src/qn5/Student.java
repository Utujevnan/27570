package qn5;

public class Student extends Entity {
    private String studentName;
    private String studentID;
    private int age;

    public Student(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String studentName, String studentID, int age) {
        super(id, createdDate, updatedDate);
        if (studentName == null || studentName.isEmpty()) throw new IllegalArgumentException("studentName required");
        if (studentID == null || studentID.isEmpty()) throw new IllegalArgumentException("studentID required");
        if (age <= 0) throw new IllegalArgumentException("age must be > 0");
        this.studentName = studentName;
        this.studentID = studentID;
        this.age = age;
    }

    public String getStudentName() { return studentName; }

    public String getStudentID() { return studentID; }

    public int getAge() { return age; }
}
