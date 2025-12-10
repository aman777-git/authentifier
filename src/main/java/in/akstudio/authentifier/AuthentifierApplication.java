package in.akstudio.authentifier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AuthentifierApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuthentifierApplication.class, args);
        System.out.println("App running...");
	}

}
