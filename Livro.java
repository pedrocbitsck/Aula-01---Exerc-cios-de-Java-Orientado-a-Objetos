package exercicio7;
public class Livro {
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private boolean disponivel;

    public Livro(String titulo, String autor, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true;
    }

    public void emprestar() {
        disponivel = false;
        System.out.println("Livro emprestado");
    }

    public void devolver() {
        disponivel = true;
        System.out.println("Livro devolvido");
    }
}
