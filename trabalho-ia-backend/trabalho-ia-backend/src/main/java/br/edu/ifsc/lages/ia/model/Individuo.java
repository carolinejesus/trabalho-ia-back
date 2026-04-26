package br.edu.ifsc.lages.ia.model;

//classe que representa um indivíduo na população, contendo o cromossomo (solução), o custo de construção e a aptidão
public class Individuo implements Comparable<Individuo> {
    private boolean[] cromossomo;
    private double custoConstrucao; 
    private double aptidao;

    public Individuo(int tamanhoDNA) {
        this.cromossomo = new boolean[tamanhoDNA];
    }

    public boolean[] getCromossomo() {
        return cromossomo;
    }

    public double getCustoConstrucao() {
        return custoConstrucao;
    }

    public void setCustoConstrucao(double custoConstrucao) {
        this.custoConstrucao = custoConstrucao;
    }

    public double getAptidao() {
        return aptidao;
    }

    public void setAptidao(double aptidao) {
        this.aptidao = aptidao;
    }

    @Override
    public int compareTo(Individuo outro) {
        return Double.compare(this.aptidao, outro.aptidao);
    }   
}