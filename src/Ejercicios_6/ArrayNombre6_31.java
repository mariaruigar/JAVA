package Ejercicios_6;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class ArrayNombre6_31 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String[] nombres = {"Paco", "Ana", "Pepe", "Juan", "Carlos", "Laura"};
		System.out.println("Dime un nombre y te digo si aparece en mi lista: ");
		String nombre=sc.nextLine();
		System.out.println(Arrays.toString(nombres));

		for(int i=0; i<nombres.length; i++) {
			if (nombres[i].equals(nombre)) {
				String [] igual= nombre.equalsIgnoreCase(nombres);
				System.out.println("Si está en la lista");
				
			}	else {
				System.out.println("NO está en la lista");
			}
		}
		
		
	}

}

