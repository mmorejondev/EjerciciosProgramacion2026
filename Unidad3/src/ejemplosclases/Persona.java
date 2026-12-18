package ejemplosclases;

public class Persona {

	//Atributos
	private String nombre;
	int edad;
	
	public Persona() {
	}
	
	public Persona(String nombre,int edad) {
		this.nombre=nombre;
		this.edad=edad;
	}
	
	//Métodos
	
	void mostrarInfo() {
		System.out.println("Soy una persona, me llamo " + this.nombre + " y tengo " + this.edad + " años.");
	}
	
	public void saludar() {
		System.out.println("Hola, mi nombre es " + this.nombre + " y tengo " + this.edad + " años.");
	}
	
}
