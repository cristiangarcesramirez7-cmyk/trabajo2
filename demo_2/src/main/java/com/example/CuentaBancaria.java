package com.example;

public class CuentaBancaria {
    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, double saldo){
        this.titular = titular;
        if(saldo < 0){
            this.saldo = 0;
        }
        else
        {
            this.saldo = saldo;
        }
    }
    public String getTitular(){
            return titular;
        }
    public void setTitular(String titular) {
        this.titular = titular;
    }
    public double getSaldo(){
        return saldo;
    }

    public void depositar(double cantidad){
        if(cantidad > 0){
            this.saldo = this.saldo + cantidad;
        }
    }

    public void retirar(double cantidad){
        if(cantidad > 0){
            if(cantidad <= saldo){
                    this.saldo = this.saldo - cantidad;
            }
            else{
                System.out.println("saldo insuficiente");
            }
        }
    }
}
