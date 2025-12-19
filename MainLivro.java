package exercicio7;
public class MainLivro {
    public static void main(String[] args) {
        Livro l = new Livro("Java Básico", "Autor X", 2024);
        l.emprestar();
        l.devolver();
    }
}
