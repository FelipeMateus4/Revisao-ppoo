package br.com.revisao.ppoo.encapsulamento;

public class StatusIncorreto {
    public int vidaAtual;
    public int vidaMaxima;
    public String nome;

    public StatusIncorreto(String nome, int vidaMaxima) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome inválido");
        if (vidaMaxima <= 0) throw new IllegalArgumentException("Vida máxima deve ser > 0");
        this.nome = nome;
        this.vidaMaxima = vidaMaxima;
        this.vidaAtual = vidaMaxima;
    }

    public void receberDano(int dano) {
        if (dano <= 0) return;
        vidaAtual -= dano;
        normalizar();

    }

    public void curar(int qtd) {
        if (qtd <= 0) return;
        vidaAtual += qtd;
        normalizar();
    }

    public double percentualVida() {
        if (vidaMaxima <= 0) return 0; 
        return (vidaAtual * 100.0) / vidaMaxima;
    }

    public String resumo() {
        return nome + " Vida: " + vidaAtual + "/" + vidaMaxima + " (" + String.format("%.1f", percentualVida()) + "%)";
    }

    public void fullLife() {
        vidaMaxima = 100;
        vidaAtual = vidaMaxima;
    }

    public int getVida() {
        return vidaAtual;
    }

    public void normalizar() {
        if (vidaMaxima <= 0) vidaMaxima = 1;
        if (vidaAtual < 0) vidaAtual = 0;
        if (vidaAtual > vidaMaxima) vidaAtual = vidaMaxima;
    }
}
