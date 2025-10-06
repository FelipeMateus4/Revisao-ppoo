package br.com.revisao.ppoo.relacionamentos.ex3;

public class Livro {
    private final String titulo;

    public Livro(String titulo) { this.titulo = titulo; }
    public String getTitulo() { return titulo; }
    @Override public String toString() { return '"' + titulo + '"'; }
}
