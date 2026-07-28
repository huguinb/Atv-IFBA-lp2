public class Tecnico extends Funcionario {

    private double insalubridade;

    public Tecnico(int matricula, String nome, double salario, double insalubridade) {
        super(matricula, nome, salario);
        this.insalubridade = insalubridade;
    }

    @Override
    public double calcularSalario() {
        return salario + insalubridade;
    }
}