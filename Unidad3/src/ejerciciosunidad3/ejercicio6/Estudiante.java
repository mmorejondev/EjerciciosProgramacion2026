package ejerciciosunidad3.ejercicio6;

public class Estudiante {

	private String nombre;
	private int edad;
	private double calificacion;
	
	public Estudiante(String n, int e, double c) {
		this.nombre=n;
		this.edad=e;
		this.calificacion=c;
	}
	
	public Estudiante() {}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		if (!nombre.equals(""))
			this.nombre = nombre;
		else {
			System.out.println("El nombre no puede estar vacío.");
		}
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		if (edad>0) {
			this.edad = edad;
		}else {
			System.out.println("La edad no puede ser negativa.");
		}
		
	}

	public double getCalificacion() {
		return calificacion;
	}

	public void setCalificacion(double calificacion) {
		
		if (calificacion>=0)
			this.calificacion = calificacion;
		else {
			System.out.println("La calificación no puede ser negativa.");
		}
			
	}
	
	public void mostrarInformacion() {
		System.out.println("Nombre: " + this.nombre + " - Edad: " + this.edad + " - Calificación: " + this.calificacion);
	}
	
	public static boolean aprueba(double nota) {
		boolean aprueba=false;
		if (nota>=5) {
			aprueba=true;
		}
		return aprueba;
	}
	public static boolean esMenorDeEdad(int edad) {
		boolean esMenor=false;
		if (edad<18) {
			esMenor=true;
		}
		return esMenor;
	}
	
	
	
	
	
	
	
	
}
