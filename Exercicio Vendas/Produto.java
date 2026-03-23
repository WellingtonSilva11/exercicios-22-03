public class Produto {

    public int id;
    public String nome;
    public float preco;

    public Produto(int id, String nome, float preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public String toString() {
        return nome + " - R$ " + preco;
    }
}