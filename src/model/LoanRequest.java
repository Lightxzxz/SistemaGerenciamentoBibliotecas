package model;
import java.time.LocalDate;
import java.util.*;
public class LoanRequest {
    public String id; public Student aluno; public Employee atendente; public LibraryUnit unidade;
    public List<Book> livros = new ArrayList<>();
    public LocalDate dataEmprestimo, dataPrevistaDevolucao; public boolean renovacaoAprovada = false;
    public LoanRequest(String id, Student aluno, Employee atendente, LibraryUnit unidade, LocalDate dataEmprestimo, int dias){
        this.id=id; this.aluno=aluno; this.atendente=atendente; this.unidade=unidade; this.dataEmprestimo=dataEmprestimo;
        this.dataPrevistaDevolucao=dataEmprestimo.plusDays(dias);
    }
    public void addBook(Book b){ livros.add(b); }
    @Override public String toString(){ return "Req:"+id+" Aluno:"+aluno.ra+" Livros:"+livros.size()+" Prev.Dev:"+dataPrevistaDevolucao; }
}