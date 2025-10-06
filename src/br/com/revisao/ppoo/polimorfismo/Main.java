package br.com.revisao.ppoo.polimorfismo;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Forma> formas = new ArrayList<>();
        formas.add(new Circulo(2.5));
        formas.add(new Retangulo(4, 3));
        formas.add(new Circulo(1));

        System.out.println("Demonstração de ABSTRAÇÃO e POLIMORFISMO:");
        for (Forma f : formas) {
            System.out.printf("%s -> Área: %.2f | Perímetro: %.2f%n", f, f.calcularArea(), f.calcularPerimetro());
        }
    }
}
