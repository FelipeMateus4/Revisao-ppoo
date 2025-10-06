package br.com.revisao.ppoo.overload;

public class UtilConversor {

    public String paraTexto(int valor) { return Integer.toString(valor); }
    public String paraTexto(double valor) { return String.format("%.2f", valor); }
    public String paraTexto(boolean valor) { return valor ? "verdadeiro" : "falso"; }
    public String paraTexto(Object o) { return o == null ? "<nulo>" : "Objeto:" + o.toString(); }

    // Mostra diferenças sutis: chamada com literal '1' escolhe o int, com 1.0 escolhe double.
}
