package cl.duocuc.compromisoservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class CompromisoServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CompromisoServiceApplication.class, args);
    }
}
