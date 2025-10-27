import model.*;
import java.time.LocalDate;
import java.util.*;
public class LibraryManager {
    public List<Student> students = new ArrayList<>();
    public List<Book> books = new LinkedList<>();
    public List<Publisher> publishers = new ArrayList<>();
    public List<LibraryUnit> units = new ArrayList<>();
    public List<Employee> employees = new ArrayList<>();

    public Stack<Book> conferenca = new Stack<>();
    public Queue<Student> filaAtendimento = new LinkedList<>();

    public Map<String, List<LoanRecord>> emprestimosAtivosPorRA = new HashMap<>();
    public List<LoanRecord> historico = new ArrayList<>();

    public Set<String> categorias = new HashSet<>();
    private Map<String, Integer> contadorSolicitacoesPorTitulo = new HashMap<>();

    public void cadastrarStudent(Student s){ students.add(s); }
    public void cadastrarPublisher(Publisher p){ publishers.add(p); }
    public void cadastrarBook(Book b){ books.add(b); categorias.add(b.category); }
    public void cadastrarUnit(LibraryUnit u){ units.add(u); }
    public void cadastrarEmployee(Employee e){ employees.add(e); }

    public LoanRequest criarRequisicao(String id, String raAluno, String idAtendente, String unidadeCNPJ, LocalDate data, int diasPadrao, List<String> isbns){
        Student aluno = findStudentByRA(raAluno);
        Employee atendente = findEmployeeById(idAtendente);
        LibraryUnit unidade = findUnitByCNPJ(unidadeCNPJ);
        if(aluno==null||atendente==null||unidade==null) throw new RuntimeException("Dados inválidos");
        LoanRequest rq = new LoanRequest(id, aluno, atendente, unidade, data, diasPadrao);
        for(String isbn : isbns){
            Book b = findBookByISBN(isbn);
            if(b!=null && b.emprestar()){
                rq.addBook(b);
                contadorSolicitacoesPorTitulo.put(b.title, contadorSolicitacoesPorTitulo.getOrDefault(b.title,0)+1);
            } else throw new RuntimeException("Livro indisponível: "+isbn);
        }
        LoanRecord rec = new LoanRecord(rq);
        emprestimosAtivosPorRA.computeIfAbsent(aluno.ra, k->new ArrayList<>()).add(rec);
        historico.add(rec);
        return rq;
    }

    public void devolver(String raAluno, String loanId, LocalDate dataDevolucao){
        List<LoanRecord> lista = emprestimosAtivosPorRA.get(raAluno);
        if(lista==null) return;
        LoanRecord target = lista.stream().filter(r->r.request.id.equals(loanId)).findFirst().orElse(null);
        if(target==null) return;
        target.dataDevolucao=dataDevolucao;
        for(Book b: target.request.livros) conferenca.push(b);
        lista.remove(target);
        if(lista.isEmpty()) emprestimosAtivosPorRA.remove(raAluno);
    }

    public void inspecionarProximoLivroDaConferencia(boolean aprovado){
        if(conferenca.isEmpty()) return;
        Book b = conferenca.pop();
        if(aprovado) b.devolver();
    }

    public boolean solicitarRenovacaoEspecial(String raAluno, String loanId, Employee supervisor){
        if(!supervisor.supervisor) throw new RuntimeException("Funcionário não é supervisor");
        List<LoanRecord> lista = emprestimosAtivosPorRA.get(raAluno);
        LoanRecord target = lista.stream().filter(r->r.request.id.equals(loanId)).findFirst().orElse(null);
        if(target==null) return false;
        target.request.renovacaoAprovada=true;
        target.request.dataPrevistaDevolucao=target.request.dataPrevistaDevolucao.plusDays(15);
        return true;
    }

    public List<LoanRecord> alunosComAtraso(LocalDate hoje){
        List<LoanRecord> atrasos=new ArrayList<>();
        for(LoanRecord r: historico){
            if(r.dataDevolucao==null && r.request.dataPrevistaDevolucao.isBefore(hoje)) atrasos.add(r);
            else if(r.dataDevolucao!=null && r.dataDevolucao.isAfter(r.request.dataPrevistaDevolucao)) atrasos.add(r);
        }
        return atrasos;
    }

    public List<String> titulosMaisSolicitados(int topN){
        List<Map.Entry<String,Integer>> list = new ArrayList<>(contadorSolicitacoesPorTitulo.entrySet());
        list.sort((a,b)->b.getValue()-a.getValue());
        List<String> top=new ArrayList<>();
        for(int i=0;i<Math.min(topN,list.size());i++) top.add(list.get(i).getKey());
        return top;
    }

    private Student findStudentByRA(String ra){ for(Student s:students) if(s.ra.equals(ra)) return s; return null; }
    private Employee findEmployeeById(String id){ for(Employee e:employees) if(e.id.equals(id)) return e; return null; }
    private LibraryUnit findUnitByCNPJ(String c){ for(LibraryUnit u:units) if(u.cnpj.equals(c)) return u; return null; }
    private Book findBookByISBN(String isbn){ for(Book b:books) if(b.isbn.equals(isbn)) return b; return null; }
}

