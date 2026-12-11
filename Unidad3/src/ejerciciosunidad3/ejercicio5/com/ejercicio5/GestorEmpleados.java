package ejerciciosunidad3.ejercicio5.com.ejercicio5;

import java.util.Scanner;

public class GestorEmpleados {

	/*Atributos*/
	Empleado [] plantilla;
	final int NUM_EMPLEADOS=10;
	int posicionInsercion;
	
	/*Constructores*/
	public GestorEmpleados() {
		this.plantilla=new Empleado[NUM_EMPLEADOS];
		this.posicionInsercion=0;
	}
	
	public void anadirEmpleado() {
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("Añadiendo nuevo empleado...");
		System.out.println("Introduzca DNI: ");
		String dni = teclado.nextLine();
		System.out.println("Introduzca nombre: ");
		String nombre = teclado.nextLine();
		System.out.println("Introduzca puesto: ");
		String puesto = teclado.nextLine();
		System.out.println("Introduzca salario: ");
		double salario = teclado.nextDouble();
		
		Empleado nuevoEmpleado = new Empleado (dni, nombre, puesto, salario);
		this.plantilla[posicionInsercion]=nuevoEmpleado;
		this.posicionInsercion++;
		
		
	}
	
	public void mostrarEmpleados() {
		
		for (int i=0;i<posicionInsercion;i++) {
			if (this.plantilla[i]!=null)
				this.plantilla[i].mostrarInfo();
		}
		
	}
	
	public static void mostrarTotalSalarios(Empleado [] plantilla){
		double totalSalarios=0.0;
		for (int i=0;i<plantilla.length;i++) {
			if (plantilla[i]!=null)
				totalSalarios=totalSalarios+plantilla[i].salario;
		}
		System.out.println("Total salarios: " + totalSalarios + " €.");
		
	}
	
	

}
