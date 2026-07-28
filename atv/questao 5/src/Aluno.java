public class Aluno extends Pessoa {

    public Aluno(String nome, int matricula) {
        super(nome, matricula);
    }

    public void realizarMatricula() {
        System.out.println("Aluno realizou matrícula.");
    }

    @Override
    public void exibirDados() {
        System.out.println("Aluno: " + nome);
        System.out.println("Matrícula: " + matricula);
    }
}