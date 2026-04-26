package br.edu.ifsc.lages.ia.model;

//classe que representa uma rota de carga
public class RotaCarga {
    private String origem;
    private String destino;
    private double carga;

    public RotaCarga(String origem, String destino, double carga) {
        this.origem = origem;
        this.destino = destino;
        this.carga = carga;
    }

    public String getOrigem() {
        return origem;
    }

    public String getDestino() {
        return destino;
    }

    public double getCarga() {
        return carga;
    }
}