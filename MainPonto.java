package exercicio10;
public class MainPonto {
    public static void main(String[] args) {
        Ponto p1 = new Ponto(2, 3);
        Ponto p2 = new Ponto(6, 7);
        System.out.println("Distância: " + p1.calcularDistancia(p2));
    }
}
