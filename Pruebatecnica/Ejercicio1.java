package Pruebatecnica;

import java.util.Scanner;

//Dado un arreglo de enteros, devuelve el segundo número más grande.
public class Ejercicio1 {
    public static void main(String[] args) {
        int tamaño;
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese el tamaño de la lista: ");
        tamaño=entrada.nextInt();
        int [] numeros = new int[tamaño];
        for(int i=0; i<numeros.length;i++){
            System.out.print("Ingrese el numero "+(i+1)+" : ");
            numeros[i]=entrada.nextInt();
        }
        int mayor = numeros[0];//2
        int segundomayor = numeros[0];//2
        for(int i=0;i<numeros.length;i++){
            if(numeros[i]>mayor){//2
                segundomayor=mayor;
                mayor=numeros[i];
            }
            else if(numeros[i]>segundomayor && numeros[i]!=mayor){
                segundomayor=numeros[i];
            }
        }
        System.out.println("El segundo numero mayor es: "+segundomayor);

    }    
}
