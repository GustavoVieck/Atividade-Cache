package cache.vieck;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class VieckApplication {

	public static void main(String[] args) {
		SpringApplication.run(VieckApplication.class, args);
	}

}
