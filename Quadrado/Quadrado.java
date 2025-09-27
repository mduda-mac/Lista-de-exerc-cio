package Quadrado;

public class Quadrado {
    private double lado;

    public Quadrado(double lado) {
        this.lado = lado;
    }

    public void setlado(double lado) {
        if (lado < 0) {
            throw new RuntimeException("Lado inválido!");
        }
        this.lado = lado;
    }

    public double area() {
        return lado * lado;
    }
}
