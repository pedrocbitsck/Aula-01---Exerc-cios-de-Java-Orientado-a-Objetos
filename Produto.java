package exercicio9;
public class Produto {
    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public Produto(String nome, double preco, int quantidadeEmEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }

    public void vender(int quantidade) {
        quantidadeEmEstoque -= quantidade;
    }

    public void reporEstoque(int quantidade) {
        quantidadeEmEstoque += quantidade;
    }
}
