package qn4;

public class Supplier extends Entity {
    private String supplierName;
    private String supplierTIN;
    private String contact;

    public Supplier(int id, java.time.LocalDate createdDate, java.time.LocalDate updatedDate, String supplierName, String supplierTIN, String contact) {
        super(id, createdDate, updatedDate);
        if (supplierName == null || supplierName.isEmpty()) throw new IllegalArgumentException("supplierName required");
        if (supplierTIN == null || !supplierTIN.matches("\\d{9}")) throw new IllegalArgumentException("supplierTIN must be 9 digits");
        if (contact == null || !contact.matches("\\d{10}")) throw new IllegalArgumentException("contact must be 10 digits");
        this.supplierName = supplierName;
        this.supplierTIN = supplierTIN;
        this.contact = contact;
    }

    public String getSupplierName() { return supplierName; }

    public String getSupplierTIN() { return supplierTIN; }

    public String getContact() { return contact; }
}
