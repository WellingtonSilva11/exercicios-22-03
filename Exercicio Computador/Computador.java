public class Computador {

    public int id;
    public String marca;
    public Processador processador;

    public Computador(int id, String marca) {

        this.id = id;
        this.marca = marca;

        this.processador = new Processador("Intel", "i5", 3.5f);
    }

    public String toString() {
        return "Computador: " + marca + "\n" + processador.toString();
    }
}