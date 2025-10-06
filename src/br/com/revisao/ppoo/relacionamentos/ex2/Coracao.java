package br.com.revisao.ppoo.relacionamentos.ex2;

/**
 * Parte interna (COMPOSIÇÃO). Não faz sentido viver separadamente no exemplo.
 */
public class Coracao {
    private int batimentosPorMinuto;

    Coracao() { // pacote-private reforça criação controlada
        this.batimentosPorMinuto = 70; // valor médio de repouso
    }

    public int getBatimentosPorMinuto() { return batimentosPorMinuto; }

    public void aumentarBatimentos(int delta) {
        batimentosPorMinuto += delta;
        if (batimentosPorMinuto > 190) {
            batimentosPorMinuto = 190; // limite simples de segurança
        }
    }

    @Override
    public String toString() { return batimentosPorMinuto + " bpm"; }
}