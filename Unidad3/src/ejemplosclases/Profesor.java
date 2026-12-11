package ejemplosclases;

public class Profesor extends Persona{

	private String especialidad;
	
	public Profesor(String nombre, int edad, String esp) {
		this.nombre=nombre;
		this.edad=edad;
		this.especialidad=esp;
	}
	
	
	public void mostrarInfo() {
		System.out.println("Soy un profesor, me llamo " + this.nombre + " y tengo " + this.edad + " años.");
		System.out.println("Soy de la especialidad" + this.especialidad);
	}

	
	
}
