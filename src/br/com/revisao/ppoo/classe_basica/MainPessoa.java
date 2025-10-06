package br.com.revisao.ppoo.classe_basica;

public class MainPessoa {
    public static void main(String[] args) {
        System.out.println("=== Demonstração Pessoa ===");
        Pessoa p1 = new Pessoa("Ana", 25);
        Pessoa p2 = new Pessoa("Bruno", 31);

        System.out.println(p1);
        System.out.println(p2);

        p1.setIdade(26);
        p2.setNome("Bruno Silva");

        System.out.println("\nidade p1: " + p1.getIdade());
        System.out.println("idade p2: " + p2.getIdade());

        System.out.println("\nApós alterações:");
        System.out.println(p1);
        System.out.println(p2);
    }
}
