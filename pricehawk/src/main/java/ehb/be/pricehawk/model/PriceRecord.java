package ehb.be.pricehawk.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class PriceRecord {

    public PriceRecord() {
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double price;
    private LocalDateTime checkedAt;

    @ManyToOne
    private Product product;

    public PriceRecord(double price, Product product) {
        this.price = price;
        this.product = product;
        this.checkedAt = LocalDateTime.now();
    }

    public LocalDateTime getCheckedAt() {
        return checkedAt;
    }

    public Long getId() {
        return id;
    }

    public double getPrice() {
        return price;
    }

    public Product getProduct() {
        return product;
    }
}
