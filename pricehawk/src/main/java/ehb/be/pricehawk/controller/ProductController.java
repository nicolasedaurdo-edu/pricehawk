package ehb.be.pricehawk.controller;

import ehb.be.pricehawk.model.PriceRecord;
import ehb.be.pricehawk.model.PriceStats;
import ehb.be.pricehawk.model.Product;
import ehb.be.pricehawk.repository.PriceRecordRepository;
import ehb.be.pricehawk.repository.ProductRepository;
import ehb.be.pricehawk.service.PriceScraper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository repo;
    private final PriceRecordRepository priceRepo;
    private final PriceScraper scraper;

    public ProductController(ProductRepository repo, PriceRecordRepository priceRepo, PriceScraper scraper) {
        this.repo = repo;
        this.priceRepo = priceRepo;
        this.scraper = scraper;
    }

    @GetMapping
    public List<Product> getAll(){
    return  repo.findAll();
    }

    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id){
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product niet gevonden"));
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@RequestBody Product product) {
        return repo.save(product);
    }

    @GetMapping("/{id}/prices")
    public List<PriceRecord> getPrices(@PathVariable Long id){
        return priceRepo.findByProductIdOrderByCheckedAtAsc(id);
    }

    @PostMapping("/{id}/check")

    public PriceRecord checkPrice(@PathVariable Long id) {
        Product product = findProduct(id);
        double price = scraper.fetchPrice(product.getUrl(), product.getPriceSelector());        //Playwright les het prijs
        return priceRepo.save(new PriceRecord(price, product));
    }

    @GetMapping("/{id}/stats")
    public PriceStats getStats(@PathVariable Long id) {
        Product product = findProduct(id);
        List<PriceRecord> prices = priceRepo.findByProductIdOrderByCheckedAtAsc(id);
        if (prices.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nog geen prijzen voor dit product");
        }
        double lowest = prices.stream()
                .mapToDouble(PriceRecord::getPrice)
                .min()
                .orElseThrow();

        double highest = prices.stream()
                .mapToDouble(PriceRecord::getPrice)
                .max()
                .orElseThrow();

        double average = prices.stream()
                .mapToDouble(PriceRecord::getPrice)
                .average()
                .orElseThrow();
        double latest = prices.get(prices.size() - 1).getPrice();

        boolean priceDropped = prices.size() > 1
                && latest < prices.get(prices.size() - 2).getPrice();

        return new PriceStats(product.getName(), prices.size(), lowest, highest, average, latest, priceDropped);
    }

        private Product findProduct(Long id) {                  //Help Methode om geen extra code uitvoeren
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product niet gevonden"));
    }
}
