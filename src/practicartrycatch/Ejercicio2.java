package practicartrycatch;

import java.util.Scanner;

public class Ejercicio2 {
	private static Scanner teclado = new Scanner (System.in);
	public static void main(String[] args) {
		String texto;
		int numero;
		
		try {
			System.out.println("Introduce el texto:");
			texto = teclado.nextLine();
			numero = Integer.parseInt(texto);
			System.out.println("El número introducido es: " + numero);
		} catch (NumberFormatException e) {
			System.out.println("ERROR: Debes introducir un número entero");
		}

	}

}
