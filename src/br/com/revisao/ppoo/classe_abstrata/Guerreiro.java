package br.com.revisao.ppoo.classeabstrata;

public class Guerreiro extends Jogador {
    private int forca; // influencia dano físico

    public Guerreiro(String nome, int nivel, int vidaMaxima, int forca) {
        super(nome, nivel, vidaMaxima);
        if (forca <= 0) throw new IllegalArgumentException("Força deve ser > 0");
        this.forca = forca;
    }

    public int getForca() { return forca; }

    public void treinar() { this.forca += 2; }

    @Override
    public int atacar() {
        return forca * getNivel();
    }

    @Override
    public String descricao() {
        return "Guerreiro focado em dano físico (força=" + forca + ")";
    }
}
