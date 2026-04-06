package model.entities;

import model.exception.OperacaoException;

public class Account {

    private Integer numeroConta;
    private String titular;
    private Double saldo = 0.0;
    private Double limiteSaque;

    public Account(){}

     public Account(Integer numeroConta, String titular, Double limiteSaque) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.limiteSaque = limiteSaque;
    }

    public Integer getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(Integer numeroConta) {
        this.numeroConta = numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public Double getSaldo() {
        return saldo;
    }

    public Double getLimiteSaque() {
        return limiteSaque;
    }

    public void depositar(double deposito){
        this.saldo += deposito;
    }

    public void sacar(double saque) {
        validarSaque(saque);
        this.saldo -= saque; 
    }

    private void validarSaque(double saque) {
        if(saque > limiteSaque ){
            throw new OperacaoException ("Não foi possivel realizar o saque, o valor excede o limite de saque!");
        }
        if ( saque > saldo ) {
            throw new OperacaoException ("Não foi possivel realizar o saque, saldo insuficiente!");
        }
    }

    @Override
    public String toString() {
        return "Numero da Conta: " + numeroConta + " Titular: " + titular + " Saldo: " + String.format("%.2f", saldo) + " Limite de Saque: " + String.format("%.2f", limiteSaque);
    }

    
}
