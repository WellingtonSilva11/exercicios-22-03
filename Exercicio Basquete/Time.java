import java.util.ArrayList;

public class Time {

    public int id;
    public String nome, tecnico;
    public ArrayList<Atleta> atletas;

    public Time(int id, String nome, String tecnico) {
        this.id = id;
        this.nome = nome;
        this.tecnico = tecnico;
        this.atletas = new ArrayList<>();
    }

    public void contratarAtleta(Atleta a) {
        this.atletas.add(a);
        System.out.println("Atleta contratado: " + a.nome);
    }

    public String toString() {

        String texto = "Time: " + nome + "\nTecnico: " + tecnico + "\nAtletas:\n";

        for (Atleta a : atletas) {
            texto += a.toString() + "\n";
        }

        return texto;
    }
}