package br.com.revisao.ppoo.relacionamentos.ex4;

public class PessoaAssoc {
    private final String nome;

    public PessoaAssoc(String nome) { 
        this.nome = nome; 
    }

    public String getNome() { 
        return nome; 
    }
    @Override
    public String toString() { 
        return nome; 
    }
}
