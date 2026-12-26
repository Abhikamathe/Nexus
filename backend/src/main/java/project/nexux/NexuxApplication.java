package project.nexux;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"project.nexux.controllers",
		"project.nexux.DAO",
		"project.nexux.service",
		"project.nexux.config"})
@EntityScan(basePackages = {"project.nexux.entity"})
@EnableJpaRepositories(basePackages = {"project.nexux.repository"})
public class NexuxApplication {

	public static void main(String[] args) {
		SpringApplication.run(NexuxApplication.class, args);
	}

}
