package it.corso.palestra;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import it.corso.palestra.controller.InfoController;

@SpringBootTest(args = "--palestra.nome=NomeDaCLI")
class PalestraApplicationTests {

	@Autowired
	private InfoController infoController;

	@Test
	void contextLoads() {
	}

	@Test
	void commandLineArgumentOverridesPalestraName() {
		assertEquals(
				"Palestra: NomeDaCLI; orari di apertura: "
						+ "Da lunedi a venerdi: 06:00-22:00; sabato e domenica: 08:00-20:00.",
				infoController.info());
	}

}
