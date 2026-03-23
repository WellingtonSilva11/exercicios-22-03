import java.time.LocalDateTime;

public class TestaBiblioteca {

    public static void main(String[] args) {

        Leitor l1 = new Leitor(1, "Carlos");
        Livro livro1 = new Livro(1, "Dom Casmurro", "Machado de Assis");

        LocalDateTime dataEmp = LocalDateTime.now();
        LocalDateTime dataDev = dataEmp.plusDays(7);

        Emprestimo e1 = new Emprestimo(dataEmp, dataDev, l1, livro1);

        System.out.println(e1.toString());
    }
}