public class TestaComputador {

    public static void main(String[] args) {

        Computador pc1 = new Computador(1, "Dell");

        System.out.println(pc1.toString());

        pc1 = null;

        System.out.println("\nComputador removido da memoria.");
    }
}