package br.com.revisao.ppoo.relacionamentos.ex2;

/**
 * ASSOCIAÇÃO: Medico pode examinar vários SerHumano.
 * A relação é temporária e fraca: apenas usa o objeto passado.
 */
public class Medico {
    private final String nome;

    public Medico(String nome) { this.nome = nome; }

    public void examinar(SerHumano paciente) {
        System.out.println(nome + " examinando " + paciente.getNome() + " -> batimentos: " + paciente.getCoracao().getBatimentosPorMinuto());
    }
}