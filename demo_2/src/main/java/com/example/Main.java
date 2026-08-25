package com.example;

public class Main {
    public static void main(String[] args) {
        
    Libro L1 = new Libro();
    L1.MostrarDetalles();

    Libro L2 = new Libro("silver ayes", "Scott cawthon");
    L2.MostrarDetalles();

    Libro L3 = new Libro("silver ayes", "Scott cawthon", 1500);
    L3.MostrarDetalles();

    CuentaBancaria cuenta = new CuentaBancaria("sofia", 1000);
    cuenta.depositar(500);
    System.out.println(cuenta.getSaldo());
    cuenta.retirar(1600);
    System.out.println(cuenta.getSaldo());

    Estudiante e = new Estudiante("maria", 19, 2.0);
    e.mostrarInfo();
    }
}