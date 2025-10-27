package model;
public class Address {
    public String rua, numero, bairro, cidade, estado;


    public Address(String rua, String numero, String bairro, String cidade, String estado) {
        this.rua = rua;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
    }

    @Override
    public String toString(){
        return rua + ", " + numero + ", " + bairro + " - " + cidade + " / " + estado;
    }
}