package br.com.revisao.ppoo.heranca;

public class Cachorro extends Animal {
    public Cachorro(String nome) { super(nome); }

    @Override
    public String emitirSom() { return "Au au"; }
}
