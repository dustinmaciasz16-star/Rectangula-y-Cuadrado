package com.krakedev;

public class TestRectangulo {

	public static void main(String[] args) {
		
		Rectangulo rectangulo1 = new Rectangulo(4, 2);
        Rectangulo rectangulo2 = new Rectangulo(10, 5);
        Rectangulo rectangulo3 = new Rectangulo(7, 3);

        double perimetro1 = rectangulo1.calcularPerimetro();
        double perimetro2 = rectangulo2.calcularPerimetro();
        double perimetro3 = rectangulo3.calcularPerimetro();

        System.out.println("Perímetro rectángulo 1: " + perimetro1);
        System.out.println("Perímetro rectángulo 2: " + perimetro2);
        System.out.println("Perímetro rectángulo 3: " + perimetro3);

	}

}
