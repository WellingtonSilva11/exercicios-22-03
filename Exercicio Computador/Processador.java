public class Processador {

    public String marca, modelo;
    public float frequencia;

    public Processador(String marca, String modelo, float frequencia) {
        this.marca = marca;
        this.modelo = modelo;
        this.frequencia = frequencia;
    }

    public String toString() {
        return "Processador: " + marca + " " + modelo + " - " + frequencia + "GHz";
    }
}