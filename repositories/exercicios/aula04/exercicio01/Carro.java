package repositories.exercicios.aula04.exercicio01;

public class Carro extends Veiculo{
    private double EFICIENCIA = 0.20;

    @Override
    public double calcularCustoViagem(int distancia){
        return distancia * EFICIENCIA;
    }
}
