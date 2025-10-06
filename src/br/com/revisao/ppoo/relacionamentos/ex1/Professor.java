package br.com.revisao.ppoo.relacionamentos.ex1;

public class Professor {
    private final String nome;

    public Professor(String nome) { this.nome = nome; }
    public String getNome() { return nome; }

    @Override public String toString() { return "Prof." + nome; }
}
