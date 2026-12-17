package it.corso.palestra.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    private final String nomePalestra;
    private final String orarioApertura;

    public InfoController(@Value("${palestra.nome}") String nomePalestra,
                          @Value("${palestra.apertura:Orari non specificati}") String orarioApertura) {
        this.nomePalestra = nomePalestra;
        this.orarioApertura = orarioApertura;
    }

    @GetMapping("/api/info")
    public String info() {
        return "Palestra: " + nomePalestra + "; orari di apertura: " + orarioApertura;
    }
}
