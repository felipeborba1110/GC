package repositories.exercicios.aula03.exercicio02;

public class Main {
    public static void main(String[] args) throws RaioNegativoException {
        Circulo c1 = new Circulo(2);
        Circulo c2 = new Circulo(3);


        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c1.areaSombreada(c2));
    }
}
