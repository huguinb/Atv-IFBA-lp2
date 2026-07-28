public abstract class Pessoa implements Autenticavel {

    protected String nome;
    protected int matricula;

    public Pessoa(String nome, int matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    public abstract void exibirDados();

    @Override
    public void autenticar() {
        System.out.println(nome + " autenticado no sistema.");
    }
}