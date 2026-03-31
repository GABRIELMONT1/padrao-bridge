package hospital;

public abstract class Funcionario {

    protected Especialidade especialidade;
    protected float salarioBase;

    public Funcionario(float salarioBase) {
        this.salarioBase = salarioBase;
    }

    public void setEspecialidade(Especialidade especialidade) {
        this.especialidade = especialidade;
    }

    public void setSalarioBase(float salarioBase) {
        this.salarioBase = salarioBase;
    }

    public abstract float calcularSalario();
}