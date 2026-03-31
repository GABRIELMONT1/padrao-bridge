package hospital;

public class Tecnico extends Funcionario {

    public Tecnico(float salarioBase) {
        super(salarioBase);
    }

    public float calcularSalario() {
        return this.salarioBase;
    }
}