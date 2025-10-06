package br.com.revisao.ppoo.polimorfismo;

public class Retangulo implements Forma {
    private double largura;
    private double altura;

    public Retangulo(double largura, double altura) {
        if (largura <= 0 || altura <= 0) throw new IllegalArgumentException("Lados devem ser positivos");
        this.largura = largura;
        this.altura = altura;
    }

    public double getLargura() { return largura; }
    public double getAltura() { return altura; }

    @Override
    public double calcularArea() {
        return largura * altura;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (largura + altura);
    }

    @Override
    public String toString() {
        return "Retângulo (" + largura + " x " + altura + ")";
    }
}
