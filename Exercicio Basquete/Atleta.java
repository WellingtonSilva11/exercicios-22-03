public class Atleta {

    public int id;
    public String nome, posicao;

    public Atleta(int id, String nome, String posicao) {
        this.id = id;
        this.nome = nome;
        this.posicao = posicao;
    }

    public String toString() {
        return "Atleta: " + nome + " | Posicao: " + posicao;
    }
}