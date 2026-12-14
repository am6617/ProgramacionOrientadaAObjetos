package relacion6;
import java.util.Scanner;
public class PrincipalRectangulo {
	private static Scanner teclado = new Scanner (System.in);
	public static void main(String[] args) {
		Rectangulo rectangulo;
		rectangulo = crearRectangulo();
	}

	private static Rectangulo crearRectangulo() {
		Rectangulo r1 = new Rectangulo();
		
		System.out.println("Introduzca el ancho");
		r1.setAncho(teclado.nextDouble());
		
		System.out.println("Introduzca la longitud");
		r1.setLongitud(teclado.nextDouble());
		
		return r1;
	}

}
