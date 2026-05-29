/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package palindromo;

import java.util.Scanner;

public class Palindromo {

   public static boolean esPalindromo(String texto) {

        texto = texto.toLowerCase().replace(" ", "");

        String invertida = "";

        for (int i = texto.length() - 1; i >= 0; i--) {
            invertida += texto.charAt(i);
        }

        return texto.equals(invertida);
    }

    public static void main(String[] args) {
      Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese una cadena de texto: ");
        String texto = entrada.nextLine();

        if (esPalindromo(texto)) {
            System.out.println("Es un palindromo");
        } else {
            System.out.println("No es palindromo");
        }
    }
}
