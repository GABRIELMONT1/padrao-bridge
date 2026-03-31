package hospital;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TecnicoTest {

    @Test
    void deveRetornarSalarioTecnicoSemBonus() {
        Tecnico tec = new Tecnico(2800.0f);
        assertEquals(2800.0f, tec.calcularSalario(), 0.01f);
    }
}