package br.com.revisao.ppoo.classeabstrata;

public class Mago extends Jogador {
    private int poderMagico; // amplifica dano
    private int mana;
    private int manaMaxima;

    public Mago(String nome, int nivel, int vidaMaxima, int poderMagico, int manaMaxima) {
        super(nome, nivel, vidaMaxima);
        if (poderMagico <= 0) throw new IllegalArgumentException("Poder mágico deve ser > 0");
        if (manaMaxima <= 0) throw new IllegalArgumentException("Mana máxima deve ser > 0");
        this.poderMagico = poderMagico;
        this.manaMaxima = manaMaxima;
        this.mana = manaMaxima;
    }

    public int getPoderMagico() { return poderMagico; }
    public int getMana() { return mana; }

    public void regenerarMana() { mana = manaMaxima; }

    @Override
    public int atacar() {
        int custo = 5;
        if (mana < custo) {
            // ataque fraco sem mana
            return getNivel();
        }
        mana -= custo;
        return poderMagico * 2 + getNivel();
    }

    @Override
    public String descricao() {
        return "Mago especialista em dano mágico (poder=" + poderMagico + ", mana=" + mana + "/" + manaMaxima + ")";
    }
}
