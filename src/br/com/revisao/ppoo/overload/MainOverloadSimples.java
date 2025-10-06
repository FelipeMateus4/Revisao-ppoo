package br.com.revisao.ppoo.overload;

public class MainOverloadSimples {
    public static void main(String[] args) {
        OperacoesSimples op = new OperacoesSimples();

        int somaInt = op.somar(2, 3);              // usa somar(int,int)
        double somaDouble = op.somar(2.5, 1.5);    // usa somar(double,double)
        String somaTexto = op.somar("Oi", " Java"); // usa somar(String,String)
        int dupInt = op.duplicar(4);               // duplicar(int)
        double dupDouble = op.duplicar(4.5);       // duplicar(double)

        System.out.println("=== Exemplo Simples de Sobrecarga ===");
        System.out.println("somar(2,3) = " + somaInt);
        System.out.println("somar(2.5,1.5) = " + somaDouble);
        System.out.println("somar('Oi',' Java') = " + somaTexto);
        System.out.println("duplicar(4) = " + dupInt);
        System.out.println("duplicar(4.5) = " + dupDouble);

        System.out.println("\nObservação: O compilador escolhe qual método chamar pelo tipo dos argumentos.");
    }
}
