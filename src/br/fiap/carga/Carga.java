package br.fiap.carga;

import br.fiap.cliente.Cliente;

import java.util.Random;

public class Carga {
    private int id;
    private String destino;
    private double peso;
    private Cliente cliente;

    public Carga(String destino, Cliente cliente) {
        this.destino = destino;
        this.cliente = cliente;
        this.id = gerarID();
        this.peso = gerarPeso();
    }
    private int gerarID(){
        Random random = new Random();
        return random.nextInt(1000,9000);
    }
    private double gerarPeso(){
        Random random = new Random();
        return random.nextDouble(50,200);
    }

    public String getDados(){
        String aux = "";
        aux += "ID: " + id + "\n";
        aux += "Destino: " + destino + "\n";
        aux += "Peso: " + peso + "Kg\n";
        aux += cliente.getDados();

        return aux;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

}
