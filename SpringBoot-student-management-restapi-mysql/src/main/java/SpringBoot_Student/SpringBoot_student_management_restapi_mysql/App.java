package SpringCRUD.SpringBoot_StudentDetails_restapi_mysql;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;



@SpringBootApplication
@ComponentScan(basePackages = {"SpringBootCRUD.SpringBoot_StudentDetails_restapi_mysql","contoller","model",
		                      "repository","service"})
@EnableJpaRepositories(basePackages = "repository") // <-- add this
@EntityScan(basePackages = "model") 

public class App {

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
}
