public class ItemVenda {

    public int id;
    public int quantidade;
    public Produto produto;

    public ItemVenda(int id, int quantidade, Produto produto) {
        this.id = id;
        this.quantidade = quantidade;
        this.produto = produto;
    }

    public String toString() {
        return produto.nome + " | Qtd: " + quantidade + " | Total: R$ " + (produto.preco * quantidade);
    }
}