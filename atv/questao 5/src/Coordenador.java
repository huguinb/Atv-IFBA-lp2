public class Coordenador extends Pessoa {

    public Coordenador(String nome, int matricula) {
        super(nome, matricula);
    }

    public void aprovarPlanoEnsino() {
        System.out.println("Plano de ensino aprovado.");
    }

    @Override
    public void exibirDados() {
        System.out.println("Coordenador: " + nome);
        System.out.println("Matrícula: " + matricula);
    }
}