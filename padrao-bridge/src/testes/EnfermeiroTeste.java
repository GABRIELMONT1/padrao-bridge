package hospital;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EnfermeiroTest {

    @Test
    void deveRetornarSalarioEnfermeiroResidente() {
        Enfermeiro enf = new Enfermeiro(4500.0f);
        enf.setEspecialidade(new Residente());
        assertEquals(5175.0f, enf.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioEnfermeiroEspecialista() {
        Enfermeiro enf = new Enfermeiro(4500.0f);
        enf.setEspecialidade(new Especialista());
        assertEquals(5625.0f, enf.calcularSalario(), 0.01f);
    }
}