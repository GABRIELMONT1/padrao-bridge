package hospital;

public class Medico extends Funcionario {

    private int numConsultas;

    public Medico(float salarioBase) {
        super(salarioBase);
    }

    public void setNumConsultas(int numConsultas) {
        this.numConsultas = numConsultas;
    }

    public float calcularSalario() {
        return this.salarioBase * this.numConsultas * (1 + this.especialidade.percentualBonus());
    }
}