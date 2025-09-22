package org.example;

public class Main {
    public static void main(String[] args) {
        int[] Posicion = {10, 20};
        double[] Lados = {50d, 100d};
        Circulo MiCirculo = new Circulo(3d,"red", Posicion);
        Rectangulo MiRectangulo = new Rectangulo(Lados,"blue", Posicion);
        System.out.println(MiCirculo.dimeRadio());
        int[] Centro = MiCirculo.dimeCentro();
        System.out.println(Centro[0]);
        System.out.println(Centro[1]);
        System.out.println(MiRectangulo.dameColor());

        System.out.println(MiRectangulo.perimetro());
        System.out.println(MiCirculo.perimetro());

    }
}

