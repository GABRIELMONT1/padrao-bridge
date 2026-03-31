package hospital;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MedicoTest {

    @Test
    void deveRetornarSalarioMedicoCirurgiao() {
        Medico med = new Medico(350.0f);
        med.setNumConsultas(10);
        med.setEspecialidade(new Cirurgiao());
        assertEquals(4900.0f, med.calcularSalario(), 0.01f);
    }

    @Test
    void deveRetornarSalarioMedicoClinicoGeral() {
        Medico med = new Medico(350.0f);
        med.setNumConsultas(10);
        med.setEspecialidade(new ClinicoGeral());
        assertEquals(3675.0f, med.calcularSalario(), 0.01f);
    }
}