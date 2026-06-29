package ar.edu.utn.frba.ddsi.climalertasincronismo;

import ar.edu.utn.frba.ddsi.climalertasincronismo.config.WeatherApiProperties;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableConfigurationProperties(WeatherApiProperties.class)
@EnableAsync
@EnableScheduling
public class ClimalertAsincronismoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClimalertAsincronismoApplication.class, args);
    }

}
