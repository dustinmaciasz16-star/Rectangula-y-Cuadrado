package com.krakedev;

public class TestCuadrado {

	public static void main(String[] args) {
		
		Cuadrado cuadrado1 = new Cuadrado(4);
        Cuadrado cuadrado2 = new Cuadrado(3);
        Cuadrado cuadrado3 = new Cuadrado(7);

        double area1 = cuadrado1.calcularArea();
        double perimetro1 = cuadrado1.calcularPerimetro();

        double area2 = cuadrado2.calcularArea();
        double perimetro2 = cuadrado2.calcularPerimetro();

        double area3 = cuadrado3.calcularArea();
        double perimetro3 = cuadrado3.calcularPerimetro();

        System.out.println("Cuadrado 1");
        System.out.println("Área: " + area1);
        System.out.println("Perímetro: " + perimetro1);

        System.out.println("\nCuadrado 2");
        System.out.println("Área: " + area2);
        System.out.println("Perímetro: " + perimetro2);

        System.out.println("\nCuadrado 3");
        System.out.println("Área: " + area3);
        System.out.println("Perímetro: " + perimetro3);

	}

}
