package Ejercicios_6;

import java.util.Arrays;
import java.util.Scanner;

public class SumarArray6_22 {
	
	static int sumaArray(int[] num) {
		int suma=0;
		
		for(int numero : num) {
			//System.out.println("Voy a sumar: " + numero);
			suma=suma+numero;
		}
		 
		return suma;
				
	}
  public static void main(String[] args) {
	  
	Scanner sc= new Scanner(System.in);
	System.out.println("¿Cuántos números se van a introducir?");
	int[]numeros= new int[sc.nextInt()];
	//Muestra al principio los numeros del array con 0
	System.out.println(Arrays.toString(numeros));
	//Bucle for para ir a contar. Rellenamos el array
	for(int i=0; i<numeros.length; i++) {
		numeros[i]=sc.nextInt();
		//Muestra los numeros qeu se van pidiendo y en que posición están.
		System.out.printf("Hay %d %d", i + 1, numeros[i]);
		
		sumaArray(numeros);
		
	}
	//Muestra todos los datos qwue se han guardado dentro del array.
	System.out.println(Arrays.toString(numeros));
}
}
