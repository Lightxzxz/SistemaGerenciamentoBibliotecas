package model;
import java.time.LocalDate;
public class LoanRecord {
    public LoanRequest request; public LocalDate dataDevolucao;
    public LoanRecord(LoanRequest r){ this.request=r; }
    @Override public String toString(){ return request.toString()+ (dataDevolucao==null?" (ativo)":" (devolvido: "+dataDevolucao+")"); }
}