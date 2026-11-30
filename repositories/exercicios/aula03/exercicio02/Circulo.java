package repositories.exercicios.aula03.exercicio02;

public class Circulo {
    private double raio;

    public Circulo(double raio) throws RaioNegativoException {
        if (raio < 0){
            throw new RaioNegativoException();
        }
        this.raio = raio;
    }

    public double getRaio(){
        return this.raio;
    }

    public void definirRaio(double novoRaio) throws RaioNegativoException {
        if (novoRaio >= 0){
            this.raio = novoRaio;
        } else {
            throw new RaioNegativoException();
        }
    }

    public double calcularArea(){
        return Math.PI * Math.pow(this.raio,2);
    }

    public double calcularCircunferencia(){
        return 2 * Math.PI * this.raio;
    }

    public double calcularDiametro(){
        return 2 * this.raio;
    }

    public boolean ehIgual(Circulo outroCirculo){
        return outroCirculo.getRaio() == this.raio;
    }

    public double areaSombreada(Circulo outroCirculo){
        if (ehIgual(outroCirculo)){
            return 0;
        }

        Circulo maior, menor;
        if (outroCirculo.getRaio() > this.raio){
            maior = outroCirculo;
            menor = this;
        } else {
            maior = this;
            menor = outroCirculo;
        }

        return maior.calcularArea() - menor.calcularArea();
    }

    @Override
    public String toString() {
        return String.format("""
                === Circulo ===
                Raio: %f
                Área: %f
                Diâmetro: %f
                Circunferência: %f
                """,this.raio,calcularArea(),calcularDiametro(),calcularCircunferencia());
    }
}
