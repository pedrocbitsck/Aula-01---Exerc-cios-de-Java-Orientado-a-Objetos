package exercicio4;
public class MainRetangulo {
    public static void main(String[] args) {
        Retangulo r = new Retangulo(4, 3);
        System.out.println("Área: " + r.calcularArea());
        System.out.println("Perímetro: " + r.calcularPerimetro());
    }
}
