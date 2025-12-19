package exercicio9;
public class MainProduto {
    public static void main(String[] args) {
        Produto p = new Produto("Teclado", 120, 10);
        p.vender(3);
        p.reporEstoque(5);
        System.out.println("Operação realizada com sucesso");
    }
}
