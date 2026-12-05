package repositories.exercicios.aula04.exercicio03;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Tributavel> t = new ArrayList<>();
        GerenciadorDeImpostoDeRenda g = new GerenciadorDeImpostoDeRenda();

        ContaCorrente cc = new ContaCorrente();
        cc.depositar(1);
        System.out.println(cc.calcularTributos());

        t.add(cc);
        System.out.println(t);

        g.calcularTributos(t);
        System.out.println(g.getTotal());
    }
}
