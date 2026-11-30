package repositories.exercicios.aula03.exercicio01;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ContaBancaria {
    private String nome;
    private String CPF;
    private int id;
    private String banco;
    private String endereco;
    private BigDecimal saldo;
    private String horarioAtual;
    private boolean ativa;

    public ContaBancaria(String nome, String CPF, int id, String banco, String endereco, BigDecimal saldo) {
        this.nome = nome;
        this.CPF = CPF;
        this.id = id;
        this.banco = banco;
        this.endereco = endereco;
        this.saldo = saldo;
        this.horarioAtual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:MM"));
        this.ativa = true;
    }

    public void saque(double valor){
        if (!ativa){
            System.out.println("Conta inativa!");
            return;
        }
        BigDecimal valorBig = new BigDecimal(valor);
        if (this.saldo.compareTo(valorBig) >= 0){
            this.saldo = this.saldo.subtract(valorBig);
            System.out.printf("Saque de R$%.2f realizado com sucesso! Saldo atual: R$%.2f\n",valor,this.saldo);
        } else {
            System.out.println("Não foi possivel realizar o saque, não há saldo suficiente!");
        }
    }

    public void deposito(double valor){
        if (!ativa){
            System.out.println("Conta inativa!");
            return;
        }
        this.saldo = this.saldo.add(new BigDecimal(valor));
        System.out.printf("Deposito de R$%.2f realizado com sucesso! Saldo atual: R$%.2f\n",valor,this.saldo);
    }

    public void pix(double valor){
        if (!ativa){
            System.out.println("Conta inativa!");
            return;
        }
        BigDecimal valorBig = new BigDecimal(valor);
        if (this.saldo.compareTo(valorBig) >= 0){
            this.saldo = this.saldo.subtract(valorBig);
            System.out.printf("PIX de R$%.2f realizado com sucesso! Saldo atual: R$%.2f\n",valor,this.saldo);
        } else {
            System.out.println("Não foi possivel realizar o pix, não há saldo suficiente!");
        }
    }

    public void transferencia(ContaBancaria destinto, double valor){
        if (!ativa){
            System.out.println("Conta inativa!");
            return;
        }
        LocalDateTime horarioBruto = LocalDateTime.parse(this.horarioAtual,DateTimeFormatter.ofPattern("dd/MM/yyyy HH:MM"));
        if (horarioBruto.getHour() < 8 || horarioBruto.getHour() > 19){
            System.out.println("Banco fechado, não é possível fazer transferências neste horário! Horário de funcionamento: das 8h as 19h");
            return;
        }
        BigDecimal valorBig = new BigDecimal(valor);
        if (this.saldo.compareTo(valorBig) >= 0){
            this.saldo = this.saldo.subtract(valorBig);
            destinto.deposito(valor);
            System.out.printf("Transferência bancaria de R$%.2f para %s realizada com sucesso! Saldo atual: R$.2%f\n", valor, destinto.getNome(), this.saldo);
        } else {
            System.out.println("Não foi possivel realizar a transferência, não há saldo suficiente!");
        }
    }

    public void fecharConta(){
        this.ativa = false;
        this.saldo = new BigDecimal(0);
        System.out.println("Conta fechada!");
    }

    public void taxaDeManutencao(){
        LocalDateTime horarioBruto = LocalDateTime.parse(this.horarioAtual,DateTimeFormatter.ofPattern("dd/MM/yyyy HH:MM"));
        if (horarioBruto.getDayOfMonth() == 1 || horarioBruto.getHour() == 0){
            this.saldo = this.saldo.subtract(new BigDecimal(25));
        }
    }

    public String getNome() {
        return nome;
    }

    public void alterarEndereco(String novoEndereco){
        if (!ativa){
            System.out.println("Conta inativa!");
            return;
        }
        this.endereco = novoEndereco;
        System.out.println("Endereço atualizado com sucesso!");
    }

    public void verificarSaldo(){
        if (!ativa){
            System.out.println("Conta inativa!");
            return;
        }
        System.out.printf("Saldo atual: R$%.2f\n", this.saldo);
    }

    public void verificarHorario() {
        System.out.println("Horario atual:" + this.horarioAtual);
    }

    public void verificarInformacoes(){
        System.out.println(this);
    }

    @Override
    public String toString() {
        return String.format("""
                ID: %d
                Nome: %s
                CPF: %s
                Banco: %s
                Endereco: %s
                Saldo: R$%.2f
                Horario atual: %s 
                Status da Conta: %s
                """,this.id,this.nome,this.CPF,this.banco,this.endereco,this.saldo,this.horarioAtual,ativa?"Ativa":"Inativa");
    }
}
