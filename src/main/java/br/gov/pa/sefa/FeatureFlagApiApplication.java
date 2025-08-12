package br.gov.pa.sefa;

import br.gov.pa.sefa.anotacao.SefaControllerAdvice;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@SefaControllerAdvice
@EnableFeignClients
public class FeatureFlagApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(FeatureFlagApiApplication.class, args);
    }

}
