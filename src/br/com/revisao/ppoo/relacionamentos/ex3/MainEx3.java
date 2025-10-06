package br.com.revisao.ppoo.relacionamentos.ex3;

/**
 * Exemplo 3: AGREGAÇÃO somente.
 */
public class MainEx3 {
    public static void main(String[] args) {
        Livro l1 = new Livro("POO Básico");
        Livro l2 = new Livro("Estruturas de Dados");

        Biblioteca b = new Biblioteca("Central");
        b.adicionar(l1);
        b.adicionar(l2);

        System.out.println(b);
        // livros continuam existindo independentemente
        System.out.println("Livro isolado: " + l1);
    }
}
