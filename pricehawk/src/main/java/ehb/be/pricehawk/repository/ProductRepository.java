package ehb.be.pricehawk.repository;

import ehb.be.pricehawk.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
