package repositories.exercicios.aula03.exercicio02;

public class RaioNegativoException extends Exception{
    public RaioNegativoException(){
        super("O raio não pode ser um valor negativo!");
    }
}
