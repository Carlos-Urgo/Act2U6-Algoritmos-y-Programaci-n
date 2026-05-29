/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package verificaredad;

import java.util.Scanner;

public class VerificarEdad {

   public static boolean puedeVotar(int edad) {

        if (edad >= 18) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
     Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = entrada.nextInt();

        if (puedeVotar(edad)) {
            System.out.println("La persona puede votar.");
        } else {
            System.out.println("La persona NO puede votar.");
        }
    }
}
