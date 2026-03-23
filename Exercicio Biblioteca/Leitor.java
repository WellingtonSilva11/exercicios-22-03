public class Leitor {

    public int id;
    public String nome;

    public Leitor(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public String toString() {
        return "Leitor: " + nome;
    }
}