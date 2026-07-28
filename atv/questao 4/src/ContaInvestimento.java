public class ContaInvestimento extends Conta implements Investimento {

    public ContaInvestimento(int numero, String titular, double saldo) {
        super(numero, titular, saldo);
    }

    @Override
    public void renderJuros() {
        saldo += saldo * 0.10;
    }
}