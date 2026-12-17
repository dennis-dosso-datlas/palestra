package it.corso.palestra.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class OrariControllerTest {

    @Test
    void getApiOrariRestituisceGliOrariDiApertura() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new OrariController()).build();

        mockMvc.perform(get("/api/orari"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Da lunedi a venerdi: 06:00-22:00; sabato e domenica: 08:00-20:00."));
    }
}
