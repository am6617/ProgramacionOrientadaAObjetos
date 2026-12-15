package relacion6;

public class Cuenta {

	// Atributos de la cuenta
	private double saldo;
	private int numeroIngresos;
	private int numeroReintegros;

	// Constructor
	public Cuenta(double saldoInicial) {
		saldo = saldoInicial;
		numeroIngresos = 0;
		numeroReintegros = 0;
	}

	// Método para hacer un ingreso
	public void ingresar(double cantidad) {
		if (cantidad > 0) {
			saldo = saldo + cantidad;
			numeroIngresos++;
			System.out.println("Ingreso realizado correctamente.");
		} else {
			System.out.println("La cantidad debe ser mayor que 0.");
		}
	}

	// Método para hacer un reintegro
	public void reintegrar(double cantidad) {
		if (cantidad > 0 && cantidad <= saldo) {
			saldo = saldo - cantidad;
			numeroReintegros++;
			System.out.println("Reintegro realizado correctamente.");
		} else {
			System.out.println("No se puede realizar el reintegro.");
		}
	}

	// Método para consultar el saldo
	public double getSaldo() {
		return saldo;
	}

	// Método para consultar el número de ingresos
	public int getNumIngresos() {
		return numeroIngresos;
	}

	// Método para consultar el número de reintegros
	public int getNumReintegros() {
		return numeroReintegros;
	}
}
