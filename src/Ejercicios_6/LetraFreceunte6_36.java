package Ejercicios_6;

import java.util.Scanner;

public class LetraFreceunte6_36 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("dame un texto y te digo cuentas letras de cada tipo hay: ");
		String texto=sc.nextLine().toLowerCase();
		int[]sumaLetras= new int[26];
		
		for(int i=0;i<texto.length();i++) {
			char c=texto.charAt(i);
			if(c>='a' && c<='z') {
				sumaLetras[c-'a']++;
			}
		}
		
		int maxVeces=0;
		char letraMasFrecuente= ' ';
		
		for(int i=0; i<sumaLetras.length;i++) {
			if (sumaLetras[i]>0) {
				System.out.print((char)('a'+i)+": " + sumaLetras[i] + " ");
				
			}
			if (sumaLetras[i] > maxVeces) {
				maxVeces = sumaLetras[i];
				letraMasFrecuente = (char) ('a' + i);
			}
		}
		
		System.out.println("La letra más frecuente es " + letraMasFrecuente + " con " + maxVeces + " apariciones.");
		
		

	}

}
