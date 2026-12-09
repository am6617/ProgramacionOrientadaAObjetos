package ejemplos;

public class Alumno {
	
	private static final int NUMERO_DE_MODULOS = 8;
	private static final int EDAD_POR_DEFECTO = 13;
	private static final String[] ASIGNATURAS= {"PROG","BD","END","LM","SIS","DIG","SOS"};
	//Atributos
	
	private String nombre;
	private String dni;
	private String curso;
	private int edad;
	private int[]notas=new int[NUMERO_DE_MODULOS];
	
	// Metodo Constructor
	// Inicializar los atributos
	
	public Alumno ( String paramNombre, String paramDni, String paramCurso, int paramEdad) {
		nombre = paramNombre;
		dni = paramDni;
		curso = paramCurso;
		edad = paramEdad;
	}
	public Alumno ( String paramNombre, String paramDni, String paramCurso) {
		nombre = paramNombre;
		dni = paramDni;
		curso = paramCurso;
		edad = EDAD_POR_DEFECTO;
	}
	public void setCurso (String nuevoCurso ) {
		curso = nuevoCurso;
	}
	public void setNombre(String nuevoNombre ) {
		nombre = nuevoNombre;
	}
	public void setDni(String nuevoDni ) {
		dni = nuevoDni;
	}
	public void cumpleanos() {
		edad++;
	}
	
	public String getNombre() {
		return nombre;
	}
	public String getDni() {
		return dni;
	}
	public String toString() {
		String infoAlumno;
		infoAlumno="los datos del alumno son: " +nombre+","+curso+","+dni+","+edad;
		return infoAlumno;
	}
}
