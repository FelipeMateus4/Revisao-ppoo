package br.com.revisao.ppoo.encapsulamento;

public class StatusCorreto {
    private final String nome; 
    private int vidaAtual;
    private int vidaMaxima;

    public StatusCorreto(String nome, int vidaMaxima) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome inválido");
        if (vidaMaxima <= 0) throw new IllegalArgumentException("Vida máxima deve ser > 0");
        this.nome = nome;
        this.vidaMaxima = vidaMaxima;
        this.vidaAtual = vidaMaxima; 
    }

    public String getNome() { return nome; }
    public int getVidaAtual() { return vidaAtual; }
    public int getVidaMaxima() { return vidaMaxima; }

    public void receberDano(int dano) {
        if (dano <= 0) return;
        vidaAtual -= dano;
        normalizar();
    }

    public void curar(int quantidade) {
        if (quantidade <= 0) return;
        vidaAtual += quantidade;
        normalizar();
    }

    public void aumentarVidaMaxima(int extra) {
        if (extra <= 0) return;
        vidaMaxima += extra;
        fullLife();
        normalizar();
    }

    public double percentualVida() {
        return (vidaAtual * 100.0) / vidaMaxima; 
    }


    private void normalizar() {
        if (vidaMaxima <= 0) vidaMaxima = 1; 
        if (vidaAtual < 0) vidaAtual = 0;
        if (vidaAtual > vidaMaxima) vidaAtual = vidaMaxima;
    }

    private void fullLife() {
        vidaMaxima = 100;
        vidaAtual = vidaMaxima;
    }

    public int getVida() {
        return vidaAtual;
    }

    @Override
    public String toString() {
        return nome + " Vida: " + vidaAtual + "/" + vidaMaxima + " (" + String.format("%.1f", percentualVida()) + "%)";
    }
}
