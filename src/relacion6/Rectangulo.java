package relacion6;

public class Rectangulo {
	private static final int ANCHO_MAXIMO = 20;
	private static final int ANCHO_MINIMO = 1;
	private static final int LONGITUD_MAXIMA = 20;
	private static final int LONGITUD_MINIMA = 1;
	//atributos: siempre que se llame a un metodo(no estatico) está implicito
	private double longitud;
	private double ancho;

	// constructores

	public Rectangulo(double paramLongitud, double paramAncho) {

//		if (paramLongitud < LONGITUD_MINIMA || paramLongitud >= LONGITUD_MAXIMA || paramAncho < ANCHO_MINIMO
//				|| paramAncho >= ANCHO_MAXIMO) {
//			System.out.println("Parametros invalidos"); // provisional
//		}
		setLongitud(paramLongitud);
		setAncho(paramAncho);
//		longitud = paramLongitud;
//		ancho = paramAncho;
	}

	public Rectangulo() {
		longitud = LONGITUD_MINIMA;
		ancho = ANCHO_MINIMO;
	}

	// metodos set y get
	public double getLongitud() {
		return longitud;
	}

	public double getAncho() {
		return ancho;
	}

	public void setLongitud(double nuevaLongitud) {
		if (nuevaLongitud < LONGITUD_MINIMA || nuevaLongitud >= LONGITUD_MAXIMA) {
			System.out.println("Error"); // provisional
		} else {
			longitud = nuevaLongitud;
		}

	}

	public void setAncho(double nuevoAncho) {
		if (nuevoAncho < ANCHO_MINIMO || nuevoAncho >= ANCHO_MAXIMO) {
			System.out.println("Error"); // provisional
		} else {
			ancho = nuevoAncho;
		}

	}

	public String toString() {
		return "Rectangulo con ancho " + ancho + " y longitud " + longitud;
	}

	public double calcularArea() {
		double area;
		area = ancho * longitud;
		return area;
	}
}