package br.gov.pa.sefa.rh;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Service
@FeignClient(name = "rh-api", url = "${microsservicos.rh-api.url}")
public interface RhClienteApi {
    @GetMapping("/servidor/{matricula}")
    RhApiResponseDTO consultarServidorMatricula(@PathVariable String matricula);
}
