package ehb.be.pricehawk;

import ehb.be.pricehawk.model.PriceRecord;
import ehb.be.pricehawk.model.Product;
import ehb.be.pricehawk.repository.PriceRecordRepository;
import ehb.be.pricehawk.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PricehawkApplication {

	public static void main(String[] args) {
		SpringApplication.run(PricehawkApplication.class, args);
		System.out.println("Open: http://localhost:8080/hello");
		System.out.println("Databank: http://localhost:8080/h2-console");
	}

	@Bean
	CommandLineRunner seed(ProductRepository repo, PriceRecordRepository priceRepo){
		return args -> {
			Product iphone = repo.save(new Product("iPhone 16 128GB", "Coolblue", "https://www.coolblue.be", null));
			repo.save(new Product("PlayStation 5", "MediaMarkt", "https://www.mediamarkt.be", null));
			repo.save(new Product("A Light in the Attic", "Books to Scrape",
					"https://books.toscrape.com/catalogue/a-light-in-the-attic_1000/index.html",
					".product_main .price_color"));
			priceRepo.save(new PriceRecord(969.00, iphone));
			priceRepo.save(new PriceRecord(949.00, iphone));
			priceRepo.save(new PriceRecord(899.00, iphone));
			System.out.println("Aantal producten in de databank: " + repo.count());
		};
	}

}
