package exercicio10;
public class Ponto {
    private int x;
    private int y;

    public Ponto(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public double calcularDistancia(Ponto outro) {
        int dx = outro.x - x;
        int dy = outro.y - y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
