package ejemplosclases;

public class Estudiante extends Persona{
	
	private String curso;
	

	public void mostrarInfo() {
		System.out.println("Soy un estudiante, me llamo " + this.nombre + " y tengo " + this.edad + " años.");
		System.out.println("Estoy en el curso " + curso);
	}


	public Estudiante(String nombre, int edad, String curso) {
		this.nombre=nombre;
		this.edad=edad;
		this.curso=curso;
	}

}
