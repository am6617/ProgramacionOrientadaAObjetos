package practicartrycatch;

import java.util.Scanner;

public class Ejercicio1 {
	private static Scanner teclado = new Scanner (System.in);
	public static void main(String[] args) {
		int numero1, numero2, resultado;
		
		
		System.out.println("Introduce el primer numero:");
		numero1 = Integer.parseInt(teclado.nextLine());
		System.out.println("Introduce el segundo numero");
		numero2 = Integer.parseInt(teclado.nextLine());
			try {
				resultado = numero1 / numero2;
				System.out.println("EL resultado es: " + resultado);
			} catch (Exception e) {
				System.out.println("ERROR,no se puede dividir entre 0");
			}
		
	}

}
