package hospital;

public class Enfermeiro extends Funcionario {

    public Enfermeiro(float salarioBase) {
        super(salarioBase);
    }

    public float calcularSalario() {
        return this.salarioBase * (1 + this.especialidade.percentualBonus());
    }
}