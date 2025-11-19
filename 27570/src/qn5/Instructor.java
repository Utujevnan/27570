package qn5;

public class Instructor extends Entity {
    private String instructorName;
    private String email;
    private String phone;

    public Instructor(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String instructorName, String email, String phone) {
        super(id, createdDate, updatedDate);
        if (instructorName == null || instructorName.isEmpty()) throw new IllegalArgumentException("instructorName required");
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) throw new IllegalArgumentException("invalid email");
        if (phone == null || !phone.matches("\\d{10}")) throw new IllegalArgumentException("phone must be 10 digits");
        this.instructorName = instructorName;
        this.email = email;
        this.phone = phone;
    }

    public String getInstructorName() { return instructorName; }

    public String getEmail() { return email; }

    public String getPhone() { return phone; }
}
