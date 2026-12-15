package Ejercicios_6;

import java.util.Arrays;
import java.util.Random;

public class FrecuenciaDados6_35 {
	
	public static int lanzarDados() {
		Random rand = new Random();
		int dado1= rand.nextInt(6)+1;
		int dado2= rand.nextInt(6)+1;
		
		return dado1+dado2;
	}
	
	 static void dibujarHistograma(int[] arr) {
		for(int i=0; i<arr.length-1; i++) {
			System.out.print((i+2) + ": \t");
			int numAsteriscos=arr[i]/100;
			for (int j=1; j<=numAsteriscos; j++) {
				System.out.print("*");
			}
				System.out.println();
		}
		
	}

	public static void main(String[] args) {
		int[]sumaDados = new int [11];
		
		for (int i=1; i<10000; i++) {
			lanzarDados();
			//Como el array empieza en 0 y lo que yo quiero guardar empieza en dos, mando el 2 al 0 y el 12 al 10
			sumaDados[lanzarDados()-2]++;
			
		}
		System.out.println(Arrays.toString(sumaDados));
		dibujarHistograma(sumaDados);
	}

}
