package br.com.revisao.ppoo.heranca;

public class MainHerancaSimples {
    public static void main(String[] args) {
        Animal a1 = new Cachorro("Rex");
        Animal a2 = new Gato("Luna");

        System.out.println("=== Herança Simples (classe base concreta) ===");
        System.out.println(a1.getNome() + " faz: " + a1.emitirSom());
        System.out.println(a2.getNome() + " faz: " + a2.emitirSom());

        Animal[] animais = { a1, a2 };
        System.out.println("\nLoop polimórfico:");
        for (Animal a : animais) {
            System.out.println(a.getNome() + " -> " + a.emitirSom());
        }
    }
}
