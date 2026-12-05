package repositories.exercicios.aula04.exercicio02;

public class Circulo extends FormaGeometrica{

    public Circulo(double raio) {
        super(raio*2, raio*2);
    }

    @Override
    public double calcularArea() {
        return Math.PI * Math.pow(this.getAltura()/2,2);
    }
}
