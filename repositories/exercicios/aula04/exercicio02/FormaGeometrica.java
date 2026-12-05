package repositories.exercicios.aula04.exercicio02;

public abstract class FormaGeometrica {
    private double altura;
    private double largura;

    public FormaGeometrica(double altura, double largura) {
        this.altura = altura;
        this.largura = largura;
    }

    public double calcularArea() {
        return this.getAltura() * this.getLargura();
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        this.largura = largura;
    }
}
