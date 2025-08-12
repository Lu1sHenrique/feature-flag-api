package br.gov.pa.sefa.rh;

import org.springframework.stereotype.Service;

@Service
public class RhServico {

    private final RhClienteApi rhClienteApi;

    public RhServico(RhClienteApi rhClienteApi) {
        this.rhClienteApi = rhClienteApi;
    }

    public RhApiResponseDTO consultarServidorMatricula(String matricula) {
        return rhClienteApi.consultarServidorMatricula(matricula.substring(0, matricula.length() - 2));
    }

}
