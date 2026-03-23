public class TestaVenda {

    public static void main(String[] args) {

        Cliente c1 = new Cliente(1, "Carlos");

        Produto p1 = new Produto(1, "Arroz", 25.0f);
        Produto p2 = new Produto(2, "Feijao", 10.0f);

        Venda v1 = new Venda(c1);

        v1.adicionarItem(1, 2, p1);
        v1.adicionarItem(2, 3, p2);

        System.out.println("\n" + v1.toString());

        v1 = null;

        System.out.println("\nVenda apagada, mas produtos ainda existem:");
        System.out.println(p1.toString());
    }
}