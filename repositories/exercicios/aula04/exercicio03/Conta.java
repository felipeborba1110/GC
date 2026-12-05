package repositories.exercicios.aula04.exercicio03;

import java.math.BigDecimal;

public class Conta implements Tributavel{
    private BigDecimal saldo;

    public Conta() {
        this.saldo = new BigDecimal(0);
    }

    public void sacar(double valor){
        BigDecimal valorBigDecimal = new BigDecimal(valor);
        if (saldo.compareTo(valorBigDecimal) >= 0){
            saldo = saldo.subtract(valorBigDecimal);
            System.out.println("Sucesso");
        }
        System.out.println("Saldo insuficiente");
    }

    public void depositar(double valor){
        saldo = saldo.add(new BigDecimal(valor));
        System.out.println("Sucesso");
    }

    public BigDecimal obterSaldo(){
        return saldo;
    }

    @Override
    public double calcularTributos() {
        return 0;
    }
}
