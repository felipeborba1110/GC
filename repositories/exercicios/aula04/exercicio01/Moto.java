package repositories.exercicios.aula04.exercicio01;

public class Moto extends Veiculo{
    private double EFICIENCIA = 0.15;

    @Override
    public double calcularCustoViagem(int distancia) {
        return distancia * EFICIENCIA;
    }
}
