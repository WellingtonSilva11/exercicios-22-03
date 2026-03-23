public class Cliente {

    public int id;
    public String nome;

    public Cliente(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public String toString() {
        return "Cliente: " + nome;
    }
}