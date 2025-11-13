package Recursion;

import java.util.Scanner;

public class Descendente {
    public static void descendentenumeros(int n){
        if (n==0) {
            return;
        }
        System.out.println(n);
        descendentenumeros(n-1);
    }
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        int numero = entrada.nextInt();
        descendentenumeros(numero);
        System.out.println("Fin");
        entrada.close();
    }
}
