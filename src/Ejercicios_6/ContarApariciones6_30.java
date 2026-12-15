package Ejercicios_6;

import java.util.Scanner;

public class ContarApariciones6_30 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("¿Qué numero del 1 al 5 quieres contar?");
		int buscado=sc.nextInt();
		int[] numero = new int [20];
		int contador=0;
		for (int i=0; i<numero.length;i++) {
			numero[i]=(int)(Math.random()*5)+1;
			System.out.print(numero[i] + " ");
			if (numero[i]==buscado) {
				contador++;
			}
		}
		System.out.println();
		System.out.println("El numero " + buscado + " aparece " + contador + " veces.");
	}

}
