import java.util.ArrayList;

public class Venda {

    public Cliente cliente; 
    public ArrayList<ItemVenda> itens; 

    public Venda(Cliente cliente) {
        this.cliente = cliente;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(int id, int quantidade, Produto produto) {

        ItemVenda item = new ItemVenda(id, quantidade, produto);

        itens.add(item);

        System.out.println("Item adicionado: " + produto.nome);
    }

    public String toString() {

        String texto = cliente.toString() + "\nItens da venda:\n";

        float total = 0;

        for (ItemVenda i : itens) {
            texto += i.toString() + "\n";
            total += i.produto.preco * i.quantidade;
        }

        texto += "Total da venda: R$ " + total;

        return texto;
    }
}