package ehb.be.pricehawk.controller;

import ehb.be.pricehawk.model.PriceRecord;
import ehb.be.pricehawk.model.Product;
import ehb.be.pricehawk.repository.PriceRecordRepository;
import ehb.be.pricehawk.repository.ProductRepository;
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

    public ProductController(ProductRepository repo, PriceRecordRepository priceRepo) {
        this.repo = repo;
        this.priceRepo = priceRepo;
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
}
