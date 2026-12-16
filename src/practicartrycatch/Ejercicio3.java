package practicartrycatch;

import java.util.Scanner;

public class Ejercicio3 {
	private static Scanner teclado = new Scanner (System.in);
	public static void main(String[] args) {
		int[] numeros = {10, 20, 30, 40, 50};
		
		int posicion;

		try {

			System.out.println("Introduce una posicion:");
			posicion = Integer.parseInt(teclado.nextLine());
			System.out.println("Numero almacenado: " + numeros[posicion]);
			
		} catch (ArrayIndexOutOfBoundsException e) {

		    System.out.println("ERROR: Esa posicion no existe");

		}
	}

}
