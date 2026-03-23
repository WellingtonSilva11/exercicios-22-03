public class Ingresso {

    public int id;
    public String assento, tipo;
    public float preco;

    public Ingresso(int id, String assento, String tipo, float preco) {
        this.id = id;
        this.assento = assento;
        this.tipo = tipo;
        this.preco = preco;
    }

    public String toString() {
        return "Assento: " + assento + " | Tipo: " + tipo + " | Preco: R$ " + preco;
    }
}