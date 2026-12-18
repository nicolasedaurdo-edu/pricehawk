package ehb.be.pricehawk.Scheduler;

import ehb.be.pricehawk.model.PriceRecord;
import ehb.be.pricehawk.repository.PriceRecordRepository;
import ehb.be.pricehawk.repository.ProductRepository;
import ehb.be.pricehawk.service.PriceScraper;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class PriceCheckJob {
    private final ProductRepository repo;
    private final PriceRecordRepository priceRepo;
    private final PriceScraper scraper;

    public PriceCheckJob(ProductRepository repo, PriceRecordRepository priceRepo, PriceScraper scraper) {
        this.repo = repo;
        this.priceRepo = priceRepo;
        this.scraper = scraper;
    }
    @Scheduled(fixedRate = 60000, initialDelay = 10000)
    public void checkAllPrices() {
        repo.findAll().stream()
                .filter(p -> p.getPriceSelector() != null)
                .forEach(p -> {
                    try {
                        double price = scraper.fetchPrice(p.getUrl(), p.getPriceSelector()); //Playwright les het prijs
                        priceRepo.save(new PriceRecord(price, p));
                        System.out.println("Prijs gecontroleerd: " + p.getName() + " = " + price);
                    } catch (Exception e) {
                        System.out.println("Fout bij " + p.getName() + ": " + e.getMessage());
                    }});
    }
}