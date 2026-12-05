package repositories.exercicios.aula04.exercicio03;

import java.math.BigDecimal;

public class ContaCorrente extends Conta{

    @Override
    public double calcularTributos() {
        return super.obterSaldo().multiply(new BigDecimal(1.01)).doubleValue();
    }
}
