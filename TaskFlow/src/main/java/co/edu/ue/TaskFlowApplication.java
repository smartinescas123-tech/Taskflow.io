package co.edu.ue;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.context.annotation.ComponentScan;
@SpringBootApplication
@EntityScan(basePackages = {"co.edu.ue.entities"})
@EnableJpaRepositories(basePackages = {"co.edu.ue.jpa"})
@ComponentScan(basePackages = {"co.edu.ue.controller", "co.edu.ue.service", "co.edu.ue.respository", "co.edu.ue.interfaces", "co.edu.ue.jpa", "co.edu.ue"})
public class TaskFlowApplication {
    public static void main(String[] args) {
        SpringApplication.run(TaskFlowApplication.class, args);
    }
}
