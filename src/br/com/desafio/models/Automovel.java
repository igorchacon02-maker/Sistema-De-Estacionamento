
package br.com.desafio.models;
public class Automovel {
    private String cor;
    private String placa;
    private String modelo;

    public Automovel(String modelo, String cor, String placa) {
        this.modelo = modelo;
        this.cor = cor;
        this.placa = placa;
    }

    public void exibirFicha() {
        System.out.println("\nModelo: " + this.modelo);
        System.out.println("Cor: " + this.cor);
        System.out.println("\nPlaca: " + this.placa);
    }

 
    

    public String getCor() {
        return this.cor;
    }

    public String getPlaca() {
        return this.placa;
    }

    public String getModelo() {
        return this.modelo;
    }
}
