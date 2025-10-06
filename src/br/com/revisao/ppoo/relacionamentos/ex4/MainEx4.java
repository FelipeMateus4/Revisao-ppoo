package br.com.revisao.ppoo.relacionamentos.ex4;

/**
 * Exemplo 4: ASSOCIAÇÃO somente.
 */
public class MainEx4 {
    public static void main(String[] args) {
        PessoaAssoc p = new PessoaAssoc("Diego");
        Carro c = new Carro("Sedan");
        System.out.println(c); // sem motorista
        c.definirMotorista(p); // associa
        System.out.println(c); // agora com motorista
        System.out.println("Pessoa continua independente: " + p);
    }
}
