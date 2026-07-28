public class Main {

    public static void main(String[] args) {

        Aluno a = new Aluno("Lucas", 101);
        Professor p = new Professor("Ana", 202);
        Coordenador c = new Coordenador("Pedro", 303);

        a.exibirDados();
        a.realizarMatricula();
        a.autenticar();

        System.out.println();

        p.exibirDados();
        p.ministrarDisciplina();
        p.autenticar();

        System.out.println();

        c.exibirDados();
        c.aprovarPlanoEnsino();
        c.autenticar();
    }
}