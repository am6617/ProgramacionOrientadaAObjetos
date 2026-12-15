package relacion6;

import java.util.Scanner;

public class PrincipalCuenta {
	private static Scanner teclado = new Scanner(System.in);

	public static void main(String[] args) {

		// Pedimos el saldo inicial
		System.out.print("Introduce el saldo inicial: ");
		double saldoInicial = teclado.nextDouble();

		// Creamos el objeto Cuenta
		Cuenta cuenta = new Cuenta(saldoInicial);

		int opcion;
		boolean salir = false;

		// Menú principal
		while (!salir) {

			System.out.println("\n--- MENU CUENTA CORRIENTE ---");
			System.out.println("1. Hacer un reintegro");
			System.out.println("2. Hacer un ingreso");
			System.out.println("3. Consultar saldo y operaciones");
			System.out.println("4. Finalizar operaciones");
			System.out.print("Elige una opcion: ");

			opcion = teclado.nextInt();

			switch (opcion) {

			case 1:
				System.out.print("Cantidad a retirar: ");
				double retirada = teclado.nextDouble();

				cuenta.reintegrar(retirada);
				break;

			case 2:
				System.out.print("Cantidad a ingresar: ");
				double ingreso = teclado.nextDouble();

				cuenta.ingresar(ingreso);
				break;

			case 3:
				System.out.println("\n--- DATOS DE LA CUENTA ---");
				System.out.println("Saldo actual: " + cuenta.getSaldo() + " euros");
				System.out.println("Numero de ingresos: " + cuenta.getNumIngresos());
				System.out.println("Numero de reintegros: " + cuenta.getNumReintegros());
				break;

			case 4:
				System.out.print("¿Realmente deseas salir? (S/N): ");
				String respuesta = teclado.next();

				if (respuesta.equalsIgnoreCase("S")) {
					salir = true;
					System.out.println("Saldo final: " + cuenta.getSaldo() + " euros");
					System.out.println("Numero total de ingresos: " + cuenta.getNumIngresos());
					System.out.println("Numero total de reintegros: " + cuenta.getNumReintegros());
					System.out.println("Gracias por utilizar el programa.");
				}
				break;

			default:
				System.out.println("Opcion no valida. Intentalo de nuevo.");
			}
		}

	}
}
