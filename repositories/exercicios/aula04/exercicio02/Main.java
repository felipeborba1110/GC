package repositories.exercicios.aula04.exercicio02;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<FormaGeometrica> formas = new ArrayList<>();

        Circulo f1 = new Circulo(2);
        Quadrado f2 = new Quadrado(2);
        Triangulo f3 = new Triangulo(3, 2);

        formas.add(f1);
        formas.add(f2);
        formas.add(f3);

        for (FormaGeometrica forma : formas){
            System.out.println("Área: " + forma.calcularArea());
        }
    }
}
