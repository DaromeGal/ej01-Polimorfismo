package org.example;

public class Rectangulo extends Figura {
private double [] lado= new double [2];

public Rectangulo(double [] lado, String color, int [] posicion){
    super(color, posicion);
    this.lado = lado;
}

public void estableceLado(double lado[]){
    this.lado=lado;
}
public double [] dimeLado(double lado[]){
    return this.lado;
}
public double perimetro() {
    return 2 * (lado[0] + lado[1]);
}
}
