package Pruebatecnica;

import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String palabra;
        String invertida;

        System.out.print("Ingrese la palabra a probar: ");
        palabra=entrada.nextLine();
        invertida = new StringBuilder(palabra).reverse().toString();
        if (palabra.equals(invertida)) {
            System.out.println(true);
        }
        else{
            System.out.println(false);
        }
    }
    
}
