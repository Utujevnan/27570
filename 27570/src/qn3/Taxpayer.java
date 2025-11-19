package qn3;

public class Taxpayer extends Entity {
    private String tin;
    private String taxpayerName;
    private String address;

    public Taxpayer(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String tin, String taxpayerName, String address) {
        super(id, createdDate, updatedDate);
        if (tin == null || !tin.matches("\\d{9}")) throw new IllegalArgumentException("tin must be 9 digits");
        if (taxpayerName == null || taxpayerName.isEmpty()) throw new IllegalArgumentException("taxpayerName required");
        if (address == null || address.isEmpty()) throw new IllegalArgumentException("address required");
        this.tin = tin;
        this.taxpayerName = taxpayerName;
        this.address = address;
    }

    public String getTin() { return tin; }

    public String getTaxpayerName() { return taxpayerName; }

    public String getAddress() { return address; }
}
