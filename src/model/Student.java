package model;
public class Student {
    public String ra, nome, curso, telefone, email;
    public Address endereco;
    public Student(String ra, String nome, String curso, String telefone, String email, Address endereco){
        this.ra = ra;
        this.nome = nome;
        this.curso = curso;
        this.telefone = telefone;
        this.email = email;
        this.endereco = endereco;
    }
    @Override public String toString(){
        return ra+" - "+nome+" ("+curso+")"; }
    }