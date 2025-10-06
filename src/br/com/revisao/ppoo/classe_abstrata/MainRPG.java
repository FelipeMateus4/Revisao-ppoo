package br.com.revisao.ppoo.classeabstrata;

import java.util.ArrayList;
import java.util.List;

public class MainRPG {
    public static void main(String[] args) {
        List<Jogador> grupo = new ArrayList<>();
        grupo.add(new Guerreiro("Thorin", 3, 60, 8));
        grupo.add(new Mago("Elora", 4, 40, 10, 25));

        System.out.println("--- Grupo ---");
        for (Jogador j : grupo) {
            System.out.println(j + " -> " + j.descricao());
        }

        System.out.println("\n--- Turno de Ataque (polimorfismo) ---");
        for (Jogador j : grupo) {
            int dano = j.atacar();
            System.out.printf("%s causou %d de dano.%n", j.getNome(), dano);
        }

        System.out.println("\n--- Demonstra dano recebido ---");
        Jogador alvo = grupo.get(0);
        alvo.receberDano(25);
        System.out.println("Após receber dano: " + alvo);
    }
}
