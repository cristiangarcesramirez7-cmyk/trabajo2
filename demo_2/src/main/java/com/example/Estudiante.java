package com.example;

public class Estudiante {
    
private String nombre;
private int edad;
private double promedio;

public Estudiante() {

}

public Estudiante(String nombre, int edad, double promedio) {
    this.nombre = nombre;
    this.edad = edad;
    this.promedio = promedio;
}

public String getNombre() {
    return nombre;
}

public void setNombre(String nombre) {
    this.nombre = nombre;
}

public int getEdad() {
    return edad;
}

public void setEdad(int edad) {
    this.edad = edad;
}

public double getPromedio() {
    return promedio;
}

public void setPromedio(double promedio) {
    this.promedio = promedio;
}

public boolean haAprobado() {
    return promedio >= 3.0;
}

public void mostrarInfo() {
    System.out.println("Nombre: " + nombre);
    System.out.println("Edad: " + edad);
    System.out.println("Promedio: " + promedio);
    System.out.println("¿Ha aprobado?: " + haAprobado());
}
}

