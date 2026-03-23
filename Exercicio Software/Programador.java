public class Programador {

    public int id;
    public String nome, linguagemPrincipal;

    public Programador(int id, String nome, String linguagemPrincipal) {
        this.id = id;
        this.nome = nome;
        this.linguagemPrincipal = linguagemPrincipal;
    }

    public String toString() {
        return "Programador: " + nome + " | Linguagem: " + linguagemPrincipal;
    }
}