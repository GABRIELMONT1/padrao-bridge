package hospital;

public class Main {
    public static void main(String[] args) {

        Tecnico tec = new Tecnico(2800.0f);
        System.out.println("Técnico: R$" + tec.calcularSalario());

        Enfermeiro enf = new Enfermeiro(4500.0f);
        enf.setEspecialidade(new Especialista());
        System.out.println("Enfermeiro Especialista: R$" + enf.calcularSalario());

        Medico med = new Medico(350.0f);
        med.setNumConsultas(10);
        med.setEspecialidade(new Cirurgiao());
        System.out.println("Médico Cirurgião (10 consultas): R$" + med.calcularSalario());
    }
}