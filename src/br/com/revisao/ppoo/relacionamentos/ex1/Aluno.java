package br.com.revisao.ppoo.relacionamentos.ex1;

public class Aluno {
    private final String nome;

    public Aluno(String nome) { this.nome = nome; }
    public String getNome() { return nome; }

    @Override public String toString() { return nome; }
}
