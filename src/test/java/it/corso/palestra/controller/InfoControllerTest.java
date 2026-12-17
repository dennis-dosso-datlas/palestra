package it.corso.palestra.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class InfoControllerTest {

    @Test
    void getApiInfoRestituisceNomeEOrari() throws Exception {
        InfoController controller = new InfoController(
                "Palestruccia",
                "Da lunedi a venerdi: 06:00-22:00; sabato e domenica: 08:00-20:00.");
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        mockMvc.perform(get("/api/info"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Palestra: Palestruccia; orari di apertura: "
                                + "Da lunedi a venerdi: 06:00-22:00; sabato e domenica: 08:00-20:00."));
    }
}
