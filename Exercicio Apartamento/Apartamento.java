public class Apartamento {

    public int numero;
    public int andar;

    public Apartamento(int numero, int andar) {
        this.numero = numero;
        this.andar = andar;
    }

    public String toString() {
        return "Apartamento " + numero + " | Andar: " + andar;
    }
}