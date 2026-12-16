package ehb.be.pricehawk.repository;

import ehb.be.pricehawk.model.PriceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PriceRecordRepository extends JpaRepository<PriceRecord, Long> {
    List<PriceRecord> findByProductIdOrderByCheckedAtAsc(Long productId);

}
