package exercicio3;
public class Carro {
    private String marca;
    private String modelo;
    private int ano;
    private boolean ligado;

    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.ligado = false;
    }

    public void ligar() {
        ligado = true;
        System.out.println("Carro ligado");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Carro desligado");
    }
}
