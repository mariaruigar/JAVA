package Laboratorios;

public class Bonus {

	public static void main(String[] args) {
		int puntos =120;
		int nivel =4;
		puntos= aplicarBonus(puntos, nivel);
		System.out.println("Puntos finales: " + puntos);

	}
	static int aplicarBonus (int puntos, int nivel) {
		if (nivel>= 3) {
			puntos = puntos + 50;
			
			
		}
		return puntos;
	}

}
