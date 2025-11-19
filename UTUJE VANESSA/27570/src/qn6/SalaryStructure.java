package qn6;

public class SalaryStructure extends Entity {
    private double basicPay;
    private double transportAllowance;
    private double housingAllowance;

    public SalaryStructure(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, double basicPay, double transportAllowance, double housingAllowance) {
        super(id, createdDate, updatedDate);
        if (basicPay < 0 || transportAllowance < 0 || housingAllowance < 0) throw new IllegalArgumentException("allowances must be >= 0");
        this.basicPay = basicPay;
        this.transportAllowance = transportAllowance;
        this.housingAllowance = housingAllowance;
    }

    public double getBasicPay() { return basicPay; }

    public double getTransportAllowance() { return transportAllowance; }

    public double getHousingAllowance() { return housingAllowance; }
}
