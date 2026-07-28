public class Main {

    public static void main(String[] args) {

        Professor p = new Professor(1, "João", 3000, 20, 50);
        Tecnico t = new Tecnico(2, "Maria", 2500, 400);
        Coordenador c = new Coordenador(3, "Carlos", 5000, 1000);

        System.out.println("Professor: R$ " + p.calcularSalario());
        System.out.println("Técnico: R$ " + t.calcularSalario());
        System.out.println("Coordenador: R$ " + c.calcularSalario());
    }
}