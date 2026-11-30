package repositories.exercicios.aula03.exercicio01;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        ContaBancaria c1 = new ContaBancaria("Jose Matias", "058.431.312-02", 01, "BB", "Logo ali", new BigDecimal(1000));

        c1.deposito(200);
        c1.saque(100);
        c1.verificarSaldo();
        c1.verificarHorario();
    }
}
