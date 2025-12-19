package exercicio8;
public class MainAluno {
    public static void main(String[] args) {
        double[] notas = {7.5, 8.0, 9.0};
        Aluno a = new Aluno("Lucas", 123, notas);
        System.out.println("Média: " + a.calcularMedia());
    }
}
