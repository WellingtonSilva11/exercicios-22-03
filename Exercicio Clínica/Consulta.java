import java.time.LocalDateTime;

public class Consulta {

    public LocalDateTime data;
    public float valor;
    public Medico medico;
    public Paciente paciente;

    public Consulta(LocalDateTime data, float valor, Medico medico, Paciente paciente) {
        this.data = data;
        this.valor = valor;
        this.medico = medico;
        this.paciente = paciente;
    }

    public String toString() {
        return "Consulta:\nData: " + data +
               "\nValor: " + valor +
               "\n" + medico +
               "\n" + paciente;
    }
}