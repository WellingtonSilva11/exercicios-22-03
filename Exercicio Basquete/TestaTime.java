public class TestaTime {

    public static void main(String[] args) {

        Atleta a1 = new Atleta(1, "Lucas", "Armador");

        Time t1 = new Time(1, "Franca Basquete", "Helinho");

        t1.contratarAtleta(a1);

        System.out.println("\nAntes de apagar o time:");
        System.out.println(t1.toString());

        t1 = null;

        System.out.println("\nDepois de apagar o time:");

        System.out.println(a1.toString());
    }
}