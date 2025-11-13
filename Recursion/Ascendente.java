package Recursion;

import java.util.Scanner;

public class Ascendente {
    public static void contador(int n){
        if(n==0){
            return; 
        }
        System.out.println(n);
        contador(n - 1);
    }
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese un numero: ");
        int numero = entrada.nextInt();
        contador(numero);
        System.out.println("Fin");
        entrada.close();

        
    }
    
}
