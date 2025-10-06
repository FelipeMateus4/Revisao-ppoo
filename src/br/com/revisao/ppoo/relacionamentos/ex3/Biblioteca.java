package br.com.revisao.ppoo.relacionamentos.ex3;

import java.util.ArrayList;
import java.util.List;

/**
 * AGREGAÇÃO pura: Biblioteca mantém referência a Livros que podem existir fora dela.
 */
public class Biblioteca {
    private final String nome;
    private final List<Livro> livros = new ArrayList<>();

    public Biblioteca(String nome) { this.nome = nome; }

    public void adicionar(Livro l) { livros.add(l); }

    @Override
    public String toString() { return "Biblioteca{" + nome + ", livros=" + livros + "}"; }
}
