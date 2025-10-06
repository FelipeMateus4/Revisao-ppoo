package br.com.revisao.ppoo.relacionamentos.ex4;

/**
 * ASSOCIAÇÃO simples: Carro pode ter um motorista (PessoaAssoc) referenciado.
 * A relação é fraca: o Carro NÃO cria nem é dono da Pessoa.
 */
public class Carro {
    private final String modelo;
    private PessoaAssoc motorista; // pode ser null (sem motorista)

    public Carro(String modelo) { 
        this.modelo = modelo; 
    }

    public void definirMotorista(PessoaAssoc p) { 
        this.motorista = p; 
    }

    @Override
    public String toString() {
        return "Carro{" + modelo + ", motorista=" + (motorista != null ? motorista : "(nenhum)") + "}";
    }
}
