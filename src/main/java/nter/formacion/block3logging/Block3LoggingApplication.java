package nter.formacion.block3logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class Block3LoggingApplication {
    private static final Logger log = LoggerFactory.getLogger(Block3LoggingApplication.class);
    public static void main(String[] args) {
        SpringApplication.run(Block3LoggingApplication.class, args);
    }

    @Bean
    CommandLineRunner testLogs() {
        return args -> {
            log.trace("Prueba trace");
            log.debug("Prueba debug");
            log.info("Prueba info");
            log.warn("Prueba warn");
            log.error("Prueba error");
        };
    }
}
