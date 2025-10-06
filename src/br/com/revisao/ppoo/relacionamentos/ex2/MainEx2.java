package br.com.revisao.ppoo.relacionamentos.ex2;

/**
 * Novo Exemplo 2:
 *  - COMPOSIÇÃO: SerHumano possui um Coração. O coração é criado dentro do humano e não faz sentido isolado.
 *  - ASSOCIAÇÃO: Medico examina diferentes SerHumano. A relação é fraca (apenas referência temporária).
 */
public class MainEx2 {
    public static void main(String[] args) {
        SerHumano h1 = new SerHumano("Alice");
        SerHumano h2 = new SerHumano("Bruno");

        System.out.println(h1); // inclui batimentos
        System.out.println(h2);

        // Simulando alteração interna (batimentos mudam após exercício)
        h1.getCoracao().aumentarBatimentos(30);
        h2.getCoracao().aumentarBatimentos(10);

        System.out.println("\nApós exercício:");
        System.out.println(h1);
        System.out.println(h2);

        Medico medico = new Medico("Dr. Carlos");
        medico.examinar(h1);
        medico.examinar(h2);
    }
}
