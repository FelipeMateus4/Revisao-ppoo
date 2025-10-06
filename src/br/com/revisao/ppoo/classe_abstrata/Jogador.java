package br.com.revisao.ppoo.classeabstrata;

public abstract class Jogador {
    private final String nome;
    private int nivel;
    private int vida; // pontos de vida atuais
    private int vidaMaxima;

    public Jogador(String nome, int nivel, int vidaMaxima) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome inválido");
        if (nivel <= 0) throw new IllegalArgumentException("Nível deve ser > 0");
        if (vidaMaxima <= 0) throw new IllegalArgumentException("Vida máxima deve ser > 0");
        this.nome = nome;
        this.nivel = nivel;
        this.vidaMaxima = vidaMaxima;
        this.vida = vidaMaxima;
    }

    public String getNome() { return nome; }
    public int getNivel() { return nivel; }
    public int getVida() { return vida; }
    public int getVidaMaxima() { return vidaMaxima; }

    public void subirNivel() {
        nivel++;
        vidaMaxima += 5;
        vida = vidaMaxima; 
    }

    public void receberDano(int dano) {
        if (dano < 0) return;
        vida -= dano;
        if (vida < 0) vida = 0;
    }

    public boolean estaVivo() { return vida > 0; }


    public abstract int atacar();

    public abstract String descricao();

    @Override
    public String toString() {
        return nome + " (Nv." + nivel + ") Vida: " + vida + "/" + vidaMaxima;
    }
}
