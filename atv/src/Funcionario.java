public abstract class Funcionario {
    protected int matricula;
    protected String nome;
    protected double salario;

    public Funcionario(int matricula, String nome, double salario) {
        this.matricula = matricula;
        this.nome = nome;
        this.salario = salario;
    }

    public abstract double calcularSalario();
}