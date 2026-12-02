package difexample;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringApp {
    public static void main(String[] args) {
        // Pornim contextul de Spring
        ApplicationContext context = SpringApplication.run(SpringApp.class, args);
        
        // Cerem o instanta de ClientComponent din context pentru a vedea ce se intampla
        ClientComponent c = context.getBean(ClientComponent.class);
    }
}