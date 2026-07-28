public class Professor extends Funcionario {

    private double horasAula;
    private double valorHora;

    public Professor(int matricula, String nome, double salario, double horasAula, double valorHora) {
        super(matricula, nome, salario);
        this.horasAula = horasAula;
        this.valorHora = valorHora;
    }

    @Override
    public double calcularSalario() {
        return salario + (horasAula * valorHora);
    }
}