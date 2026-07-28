public class Professor extends Pessoa {

    public Professor(String nome, int matricula) {
        super(nome, matricula);
    }

    public void ministrarDisciplina() {
        System.out.println("Professor ministrando disciplina.");
    }

    @Override
    public void exibirDados() {
        System.out.println("Professor: " + nome);
        System.out.println("Matrícula: " + matricula);
    }
}