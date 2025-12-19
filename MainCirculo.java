package exercicio5;
public class MainCirculo {
    public static void main(String[] args) {
        Circulo c = new Circulo(5);
        System.out.println("Área: " + c.calcularArea());
        System.out.println("Circunferência: " + c.calcularCircunferencia());
    }
}
