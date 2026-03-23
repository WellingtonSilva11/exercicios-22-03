import java.time.LocalDateTime;

public class Emprestimo {

    public LocalDateTime dataEmprestimo;
    public LocalDateTime dataDevolucaoPrevista;

    public Leitor leitor;
    public Livro livro;

    public Emprestimo(LocalDateTime dataEmprestimo, LocalDateTime dataDevolucaoPrevista, Leitor leitor, Livro livro) {

        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
        this.leitor = leitor;
        this.livro = livro;
    }

    public String toString() {
        return "Emprestimo:\n" +
               "Leitor: " + leitor.nome +
               "\nLivro: " + livro.titulo +
               "\nData emprestimo: " + dataEmprestimo +
               "\nDevolucao prevista: " + dataDevolucaoPrevista;
    }
}