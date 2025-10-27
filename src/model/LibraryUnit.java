package model;
public class LibraryUnit {
    public String cnpj, nome, responsavelLocal; public Address endereco;
    public LibraryUnit(String cnpj, String nome, Address endereco, String responsavelLocal){
        this.cnpj=cnpj; this.nome=nome; this.endereco=endereco; this.responsavelLocal=responsavelLocal;
    }
    @Override public String toString(){ return nome+" ("+cnpj+") — "+responsavelLocal; }
}