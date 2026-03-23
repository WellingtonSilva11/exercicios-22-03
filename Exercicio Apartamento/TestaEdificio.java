public class TestaEdificio {

    public static void main(String[] args) {

        Edificio e1 = new Edificio("Residencial Sol", "Rua A, 123");

        e1.construirApartamento(101, 1);
        e1.construirApartamento(102, 1);
        e1.construirApartamento(201, 2);

        System.out.println("\n" + e1.toString());

        e1 = null;

        System.out.println("Edificio removido da memoria.");
    }
}