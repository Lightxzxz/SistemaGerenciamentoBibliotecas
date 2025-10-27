package model;
public class Publisher {
    public String nome;
    public String cnpj;

    public Publisher(String nome, String cnpj){
        this.nome = nome;
        this.cnpj = cnpj;
    }

    @Override
    public String toString(){
        return nome + " (CNPJ: " + cnpj + ")";
    }
}