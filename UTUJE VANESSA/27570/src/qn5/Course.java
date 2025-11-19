package qn5;

public class Course extends Entity {
    private String courseName;
    private String courseCode;
    private int credits;

    public Course(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String courseName, String courseCode, int credits) {
        super(id, createdDate, updatedDate);
        if (courseName == null || courseName.isEmpty()) throw new IllegalArgumentException("courseName required");
        if (courseCode == null || courseCode.length() < 3) throw new IllegalArgumentException("courseCode must be >=3 chars");
        if (credits <= 0) throw new IllegalArgumentException("credits must be > 0");
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.credits = credits;
    }

    public String getCourseName() { return courseName; }

    public String getCourseCode() { return courseCode; }

    public int getCredits() { return credits; }
}
