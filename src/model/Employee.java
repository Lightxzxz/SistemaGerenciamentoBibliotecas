package model;
public class Employee {
    public String id, nome; public boolean supervisor;
    public Employee(String id, String nome, boolean supervisor){ this.id=id; this.nome=nome; this.supervisor=supervisor; }
    @Override public String toString(){ return id+" - "+nome+(supervisor?" (Supervisor)":""); }
}