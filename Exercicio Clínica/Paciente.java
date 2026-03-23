public class Paciente {

    public int id;
    public String nome, cpf;

    public Paciente(int id, String nome, String cpf) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
    }

    public String toString() {
        return "Paciente: " + nome + " | CPF: " + cpf;
    }
}