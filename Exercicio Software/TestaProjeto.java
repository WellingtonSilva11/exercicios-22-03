public class TestaProjeto {

    public static void main(String[] args) {

        Programador p1 = new Programador(1, "Carlos", "Java");
        Programador p2 = new Programador(2, "Ana", "Python");

        Projeto proj1 = new Projeto(1, "Sistema Bancario");

        proj1.adicionarProgramador(p1);
        proj1.adicionarProgramador(p2);

        proj1.listarProgramadores();

        proj1 = null;

        System.out.println("\nDepois de apagar o projeto:");
        System.out.println(p1.toString());
    }
}