package exercicio2;
public class MainContaBancaria {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("001", "Maria");
        conta.depositar(500);
        conta.sacar(200);
        System.out.println("Saldo final: " + conta.getSaldo());
    }
}
