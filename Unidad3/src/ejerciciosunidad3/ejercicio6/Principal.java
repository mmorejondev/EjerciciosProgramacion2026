package ejerciciosunidad3.ejercicio6;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {

		Scanner teclado = new Scanner(System.in);
		Estudiante e1 = new Estudiante("Lucía Gómez", 20, 8.5);
		Estudiante e2 = new Estudiante("Carlos Ruiz", 22, 6.8);
		Estudiante e3 = new Estudiante("Elena Navarro", 17, 9.4);
		Estudiante e4 = new Estudiante("Javier Morales", 21, 5.2);
		Estudiante e5 = new Estudiante("Sofía Castro", 23, 7.9);
		Estudiante e6 = new Estudiante("Diego Herrera", 16, 4.5);
		Estudiante e7 = new Estudiante("Marta Ortiz", 18, 9.8);
		Estudiante e8 = new Estudiante("Pablo Jiménez", 24, 6.1);
		Estudiante e9 = new Estudiante("Andrea Vega", 21, 8.0);

		System.out.println("Nombre del estudiante: ");
		String nombre=teclado.nextLine();
		System.out.println("Edad del estudiante: ");
		int edad=teclado.nextInt();
		teclado.nextLine();
		System.out.println("Calificación del estudiante: ");
		double calificacion=teclado.nextDouble();
		teclado.nextLine();
				
		Estudiante e10 = new Estudiante();
		e10.setNombre(nombre);
		e10.setEdad(edad);
		e10.setCalificacion(calificacion);
		
		Curso daw1 = new Curso("1º de DAW");
		
		daw1.agregarEstudiante(e1);
		daw1.agregarEstudiante(e2);	
		daw1.agregarEstudiante(e3);	
		daw1.agregarEstudiante(e4);
		daw1.agregarEstudiante(e5);
		daw1.agregarEstudiante(e6);	
		daw1.agregarEstudiante(e7);	
		daw1.agregarEstudiante(e8);
		daw1.agregarEstudiante(e9);	
		daw1.agregarEstudiante(e10);
		
		daw1.mostrarInformacionEstudiantes();
		
		//Probamos los métodos estáticos invocándolos desde la clase
		//Le pasamos como parámetro la nota de cada estudiante
		for (int i=0;i<daw1.getEstudiantes().length;i++) {
			if (daw1.getEstudiantes()[i]!=null) {
				System.out.print(daw1.getEstudiantes()[i].getNombre());
				if (Estudiante.aprueba(daw1.getEstudiantes()[i].getCalificacion()))
					System.out.println(" ha aprobado.");
				else
					System.out.println(" ha suspendido. ");
				}
			
		}
		//Probamos los métodos estáticos invocándolos desde la clase
		//Le pasamos como parámetro la edad de cada estudiante
		
		
		for (int i=0;i<daw1.getEstudiantes().length;i++) {
			if (daw1.getEstudiantes()[i]!=null) {
				System.out.print(daw1.getEstudiantes()[i].getNombre());
				if (Estudiante.esMenorDeEdad(daw1.getEstudiantes()[i].getEdad()))
					System.out.println(" es menor de edad.");
				else
					System.out.println(" es mayor de edad.");
				}
			
		}

	}

}
