import java.util.ArrayList;

public class Projeto {

    public int id;
    public String nomeProjeto;
    public ArrayList<Programador> programadores;

    public Projeto(int id, String nomeProjeto) {
        this.id = id;
        this.nomeProjeto = nomeProjeto;
        this.programadores = new ArrayList<>();
    }

    public void adicionarProgramador(Programador p) {
        this.programadores.add(p);
        System.out.println("Programador adicionado: " + p.nome);
    }

    public void listarProgramadores() {

        System.out.println("\nProjeto: " + nomeProjeto);
        System.out.println("Programadores:");

        for (Programador p : programadores) {
            System.out.println(p.toString());
        }
    }

    public String toString() {

        String texto = "Projeto: " + nomeProjeto + "\n";

        for (Programador p : programadores) {
            texto += p.toString() + "\n";
        }

        return texto;
    }
}