package ejerciciosunidad3.ejercicio5.com.ejercicio5;

public class Empleado {

	
	/*String dni, String nombre, String puesto (“Programador”, “Analista”, 
	 * “Jefe de Proyecto”) y double salario.
	 */
	
	/*Atributos*/
	String dni;
	String nombre;
	String puesto;
	double salario;
	
	/*Constructores*/

	public Empleado(String dni, String nombre, String puesto, double salario) {
		this.dni = dni;
		this.nombre = nombre;
		this.puesto = puesto;
		this.salario = salario;
	}
	
	public Empleado() {}
	
	public void mostrarInfo() {
		System.out.println("___________________________________________");
		System.out.println("DNI: " + this.dni);
		System.out.println("Nombre: " + this.nombre);
		System.out.println("Puesto: " + this.puesto);
		System.out.println("Salario: " + this.salario);
	}
	
}
