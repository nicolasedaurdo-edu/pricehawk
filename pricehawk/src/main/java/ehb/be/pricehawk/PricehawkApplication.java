package ehb.be.pricehawk;

import ehb.be.pricehawk.model.Product;
import ehb.be.pricehawk.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PricehawkApplication {

	public static void main(String[] args) {
		SpringApplication.run(PricehawkApplication.class, args);
		System.out.println("Open: http://localhost:8080/hello");
		System.out.println("Databank: http://localhost:8080/h2-console");
	}

	@Bean
	CommandLineRunner seed(ProductRepository repo){
		return args -> {
			repo.save(new Product("iPhone 16 128GB", "Coolblue", "https://www.coolblue.be"));
			repo.save(new Product("PlayStation 5", "MediaMarkt", "https://www.mediamarkt.be"));
			System.out.println("Aantal producten in de databank: " + repo.count());
		};
	}

}
