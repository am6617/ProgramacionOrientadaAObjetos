package ejemplos;

public class Principal {

	public static void main(String[] args) {
		
		Alumno alumno1 = new Alumno("PEPE PEREZ", "112255B", "1DAM", 19);
		
		Alumno alumno2 = new Alumno("LOLA PEREZ", "332255B", "1DAM", 20);
		
		Alumno alumno3 = new Alumno("ADRIAN", "221538A","1ESO", 13);
		
		alumno1.setCurso( "2DAM");
		
		alumno2.setCurso( "1BACH");
		System.out.println(alumno1.toString());
		System.out.println(alumno2.toString());
		
		System.out.println("El nombre del primer alumno es: " + alumno1.getNombre());
		System.out.println("El dni del primer alumno es: " + alumno1.getDni());
	}

}
