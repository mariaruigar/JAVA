package Laboratorios;

public class Primos_CazandoErrores {

	public static void main(String[] args) {
		System.out.println("2 -> " + esPrimo(2));
		System.out.println("7 -> " + esPrimo(7));
		System.out.println("10 -> " + esPrimo(10));
		System.out.println("13 -> " + esPrimo(13));
		System.out.println("21 -> " + esPrimo(21));
		System.out.println("1 -> " + esPrimo(1));
		System.out.println("9 -> " + esPrimo(9));
		System.out.println("15 -> " + esPrimo(15));
		System.out.println("49 -> " + esPrimo(49));
		System.out.println("97 -> " + esPrimo(97));
		
		
		

	}
	
	static boolean esPrimo(int n) {
		if(n<2) {
			return false;
			
		}
		for (int divisor = 2; divisor < n; divisor++) {
			if (n % divisor ==0) {
				return false;
			} 
		}
				return true;
			
		}
	}


