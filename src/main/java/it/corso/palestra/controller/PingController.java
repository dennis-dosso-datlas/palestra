package it.corso.palestra.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingController {

    private final String nomeApplicazione;
    private final String nomeBiblioteca;

    public PingController(@Value("${spring.application.name}") String nomeApplicazione,
                          @Value("${biblioteca.nome:BiblioTech}") String nomeBiblioteca) 
    {
	    // legge i valori dei campi dai file properties
        this.nomeApplicazione = nomeApplicazione;
        this.nomeBiblioteca = nomeBiblioteca;
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong da " + nomeApplicazione + " (" + nomeBiblioteca + ")";
    }
}
