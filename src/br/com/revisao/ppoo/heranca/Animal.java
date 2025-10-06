package br.com.revisao.ppoo.heranca;

public class Animal {
    private final String nome;

    public Animal(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }

    public String emitirSom() {
        return "(som genérico)";
    }
}
