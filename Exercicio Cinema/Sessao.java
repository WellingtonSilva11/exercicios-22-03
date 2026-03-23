import java.time.LocalDateTime;
import java.util.ArrayList;

public class Sessao {

    public int id;
    public LocalDateTime horario;
    public int sala;

    public Filme filme;
    public ArrayList<Ingresso> ingressos;

    public Sessao(int id, LocalDateTime horario, int sala) {
        this.id = id;
        this.horario = horario;
        this.sala = sala;
        this.ingressos = new ArrayList<>();
    }

    public void vincularFilme(Filme f) {
        this.filme = f;
        System.out.println("Filme vinculado: " + f.getTitulo());
    }

    public void venderIngresso(int id, String assento, String tipo, float preco) {

        Ingresso i = new Ingresso(id, assento, tipo, preco);

        ingressos.add(i);

        System.out.println("Ingresso vendido: " + assento);
    }

    public String toString() {

        String texto = "Sessao - Sala: " + sala +
                       "\nHorario: " + horario +
                       "\n" + filme +
                       "\nIngressos:\n";

        float total = 0;

        for (Ingresso i : ingressos) {
            texto += i.toString() + "\n";
            total += i.preco;
        }

        texto += "Total arrecadado: R$ " + total;

        return texto;
    }
}