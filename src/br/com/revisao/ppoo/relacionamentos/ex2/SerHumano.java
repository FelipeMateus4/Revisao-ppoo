package br.com.revisao.ppoo.relacionamentos.ex2;

/**
 * COMPOSIÇÃO: SerHumano cria e é dono do Coracao.
 */
public class SerHumano {
    private final String nome;
    private final Coracao coracao; // composição (forte)

    public SerHumano(String nome) {
        this.nome = nome;
        this.coracao = new Coracao(); // criado dentro: parte do todo
    }

    public String getNome() { return nome; }
    public Coracao getCoracao() { return coracao; }

    @Override
    public String toString() {
        return "SerHumano{" + nome + ", coracao=" + coracao + "}";
    }
}