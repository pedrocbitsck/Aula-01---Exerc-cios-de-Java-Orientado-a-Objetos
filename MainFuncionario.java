package exercicio6;
public class MainFuncionario {
    public static void main(String[] args) {
        Funcionario f = new Funcionario("Carlos", 3000, "RH");
        f.aumentarSalario(10);
        System.out.println("Novo salário: " + f.getSalario());
    }
}
