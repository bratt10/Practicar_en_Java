package Recursion;

import java.util.Scanner;

public class Tabladesuma {
    public static void sumarNumeros(int n, int b){
        if (n==0) {
            return;
        }
        sumarNumeros(n - 1, b);
        System.out.println(b+"+"+n+"="+(b+n));
    }
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Cantidad de la tabla: ");
        int cantidad = entrada.nextInt();
        System.out.print("Numero de la tabla de suma: ");
        int numeroasumar=entrada.nextInt();
        sumarNumeros(cantidad, numeroasumar);
        
        entrada.close();
    }
    
}
