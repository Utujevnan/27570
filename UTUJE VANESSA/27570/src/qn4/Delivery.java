package qn4;

import java.time.LocalDate;

public class Delivery extends Entity {
    private LocalDate deliveryDate;
    private String deliveredBy;

    public Delivery(int id, LocalDate createdDate, LocalDate updatedDate, LocalDate deliveryDate, String deliveredBy) {
        super(id, createdDate, updatedDate);
        if (deliveryDate == null) throw new IllegalArgumentException("deliveryDate required");
        if (deliveredBy == null || deliveredBy.isEmpty()) throw new IllegalArgumentException("deliveredBy required");
        this.deliveryDate = deliveryDate;
        this.deliveredBy = deliveredBy;
    }

    public LocalDate getDeliveryDate() { return deliveryDate; }

    public String getDeliveredBy() { return deliveredBy; }
}
