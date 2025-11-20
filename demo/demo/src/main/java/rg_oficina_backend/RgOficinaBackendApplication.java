package rg_oficina_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "rg_oficina_backend.demo")
public class RgOficinaBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(RgOficinaBackendApplication.class, args);
    }
}