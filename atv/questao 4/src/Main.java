public class Main {

    public static void main(String[] args) {

        ContaCorrente cc = new ContaCorrente(1, "João", 1000);
        ContaPoupanca cp = new ContaPoupanca(2, "Maria", 2000);
        ContaInvestimento ci = new ContaInvestimento(3, "Carlos", 5000);

        cc.depositar(500);
        cc.consultarSaldo();

        cp.sacar(300);
        cp.consultarSaldo();

        ci.renderJuros();
        ci.consultarSaldo();
    }
}