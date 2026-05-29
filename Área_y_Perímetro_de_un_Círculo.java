/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package área_y_perímetro_de_un_círculo;

import java.util.Scanner;

public class Área_y_Perímetro_de_un_Círculo {

      public static double calcularArea(double radio) {
        return Math.PI * radio * radio;
    }

    public static double calcularPerimetro(double radio) {
        return 2 * Math.PI * radio;
    }
    public static void main(String[] args) {
        
      Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el radio del circulo: ");
        double radio = entrada.nextDouble();

        double area = calcularArea(radio);
        double perimetro = calcularPerimetro(radio);

        System.out.println("Area del circulo: " + area);
        System.out.println("Perimetro del circulo: " + perimetro);
    }
}
