import java.util.ArrayList;

public class Edificio {

    public String nome, endereco;
    public ArrayList<Apartamento> apartamentos;

    public Edificio(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        this.apartamentos = new ArrayList<>();
    }

    public void construirApartamento(int num, int andar) {

        Apartamento ap = new Apartamento(num, andar);

        apartamentos.add(ap);

        System.out.println("Apartamento construido: " + num);
    }

    public String toString() {

        String texto = "Edificio: " + nome + "\nEndereco: " + endereco + "\nApartamentos:\n";

        for (Apartamento a : apartamentos) {
            texto += a.toString() + "\n";
        }

        return texto;
    }
}