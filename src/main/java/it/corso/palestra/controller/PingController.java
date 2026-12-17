package it.corso.palestra.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingController {

    private final String nomeApplicazione;
    private final String nomePalestra;

    public PingController(@Value("${spring.application.name}") String nomeApplicazione,
                          @Value("${palestra.nome:Palestrissima}") String nomePalestra) 
    {
	    // legge i valori dei campi dai file properties
        this.nomeApplicazione = nomeApplicazione;
        this.nomePalestra = nomePalestra;
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong da " + nomeApplicazione + " (" + nomePalestra + ")";
    }
}
