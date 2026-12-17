package it.corso.palestra.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrariController {

    @GetMapping("/api/orari")
    public String orari() {
        return "Da lunedi a venerdi: 06:00-22:00; sabato e domenica: 08:00-20:00.";
    }
}
