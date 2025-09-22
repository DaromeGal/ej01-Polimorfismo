package org.example;

public abstract class Figura {
    private String colorFigura;
    private int [] posicion= new int[2];

    public Figura(){
        colorFigura = "black";
        posicion[0] = 0;
        posicion[1] = 0;
    }
    public Figura(String color){
        this.colorFigura = color;
    }
    public Figura(String color, int posicion[]){
        this.colorFigura = color;
        this.posicion=posicion;
    }
    public String dameColor(){
        return this.colorFigura;
    }
    public void estableceColor(String color){
        this.colorFigura = color;
    }
    public void establecePosicion(int [] posicion){
        this.posicion= posicion;
    }
    public int[] damePosicion(){
        return this.posicion;
    }
    public int[] dimeCentro(){
        return this.posicion;
    }

    public abstract double perimetro();
}
