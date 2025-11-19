package qn2;

public class Passenger extends Entity {
    private String passengerName;
    private int age;
    private String gender;

    public Passenger(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String passengerName, int age, String gender) {
        super(id, createdDate, updatedDate);
        if (passengerName == null || passengerName.isEmpty()) throw new IllegalArgumentException("passengerName required");
        if (age <= 0) throw new IllegalArgumentException("age must be > 0");
        if (!"Male".equalsIgnoreCase(gender) && !"Female".equalsIgnoreCase(gender) && !"Other".equalsIgnoreCase(gender)) throw new IllegalArgumentException("invalid gender");
        this.passengerName = passengerName;
        this.age = age;
        this.gender = gender;
    }

    public String getPassengerName() { return passengerName; }

    public int getAge() { return age; }

    public String getGender() { return gender; }
}
