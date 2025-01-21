
public class Main {

    public static void main(String[] args) {
        Cliente moyses = new Cliente();
        moyses.setNome("Moyses Emanuel");

        Conta cc = new ContaCorrente(moyses);
        Conta poupanca = new ContaPoupanca(moyses);

        cc.depositar(100);
        cc.transferir(100, poupanca);

        cc.imprimirExtrato();
        poupanca.imprimirExtrato();
    }

}