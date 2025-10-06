package br.com.revisao.ppoo.encapsulamento;

public class MainEncapsulamento {
    public static void main(String[] args) {
        System.out.println("=== DEMONSTRAÇÃO: MÉTODO PRIVADO vs PÚBLICO INDEVIDO ===\n");

        // incorreto
        StatusIncorreto incorreto = new StatusIncorreto("Hero", 100);
        System.out.println("Inicial (incorreto): " + incorreto.resumo());

        incorreto.vidaAtual = 5000;    
        incorreto.vidaMaxima = -20;    
        incorreto.nome = null;        

        System.out.println("nome=" + incorreto.nome + ", vida=" + incorreto.vidaAtual + "/" + incorreto.vidaMaxima);

        incorreto.normalizar();
        incorreto.fullLife();

        System.out.println("Após normalizar() público: " + incorreto.resumo() + "  <-- parece ok, mas origem do erro foi escondida");

        System.out.println(incorreto.vidaAtual);

        // correto
        StatusCorreto correto = new StatusCorreto("Hero", 100);

        correto.receberDano(20);

        System.out.println("Correto após dano: " + correto);
        System.out.println("No correto não consigo chamar normalizar() diretamente (detalhe interno encapsulado).");
        System.out.println("Campos e método interno protegidos impedem mascarar corrupção no correto.");
    }
}
