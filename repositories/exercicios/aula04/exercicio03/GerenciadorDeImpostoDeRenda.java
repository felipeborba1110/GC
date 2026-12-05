package repositories.exercicios.aula04.exercicio03;

import java.math.BigDecimal;
import java.util.List;

public class GerenciadorDeImpostoDeRenda {
    private BigDecimal totalTributos = new BigDecimal(0);

    public BigDecimal getTotal(){
        return totalTributos;
    }

    public void calcularTributos(List<Tributavel> itens){
        for (Tributavel item : itens){
            totalTributos = totalTributos.add(new BigDecimal(item.calcularTributos()));
        }
    }
}
