public class Livro {

    public int id;
    public String titulo, autor;

    public Livro(int id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
    }

    public String toString() {
        return "Livro: " + titulo + " | Autor: " + autor;
    }
}