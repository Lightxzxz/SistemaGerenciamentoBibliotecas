import model.*;
import java.time.LocalDate;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        LibraryManager system = new LibraryManager();


        Publisher publisher1 = new Publisher("Campus Publisher", "12345678000199");
        system.cadastrarPublisher(publisher1);


        Address libraryAddress = new Address("Rua das Flores", "100", "Centro", "São Paulo", "SP");
        LibraryUnit library = new LibraryUnit("12345678000188", "Central Library", libraryAddress, "Maria Souza");
        system.cadastrarUnit(library);


        Address studentAddress = new Address("Rua das Palmeiras", "50", "Jardim", "São Paulo", "SP");
        Student student1 = new Student("202301", "João Silva", "Engineering", "11999999999", "joao.silva@university.edu", studentAddress);
        system.cadastrarStudent(student1);

        // Register books
        Book book1 = new Book("Data Structures", "N. Wirth", 2010, "9788575222803", "Computing", 3, publisher1);
        Book book2 = new Book("Algorithms", "R. Sedgewick", 2015, "9788535289629", "Computing", 2, publisher1);
        system.cadastrarBook(book1);
        system.cadastrarBook(book2);


        Employee employee1 = new Employee("E001", "Carlos Pereira", false);
        system.cadastrarEmployee(employee1);

        system.criarRequisicao(
                "REQ001",
                student1.ra,
                employee1.id,
                library.cnpj,
                LocalDate.now(),
                7,
                Arrays.asList(book1.isbn, book2.isbn)
        );


        system.devolver(student1.ra, "REQ001", LocalDate.now().plusDays(10));

        while (!system.conferenca.isEmpty()) {
            system.inspecionarProximoLivroDaConferencia(true);
        }

        System.out.println("\n--- Títulos mais solicitados ---");
        for (String title : system.titulosMaisSolicitados(5)) {
            System.out.println("- " + title);
        }

        System.out.println("\n--- Alunos com atrasos ---");

        for (LoanRecord r : system.alunosComAtraso(LocalDate.now().plusDays(10))) {
            System.out.println(r.request.aluno.nome + " - " + r.request.id);
        }

        System.out.println("\nProcesso finalizado com sucesso!");
    }
}