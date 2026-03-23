public class Medico {

    public int id;
    public String nome, especialidade;

    public Medico(int id, String nome, String especialidade) {
        this.id = id;
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public String toString() {
        return "Medico: " + nome + " | Especialidade: " + especialidade;
    }
}