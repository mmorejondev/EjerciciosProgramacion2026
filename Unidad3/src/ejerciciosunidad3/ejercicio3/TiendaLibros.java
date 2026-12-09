package ejerciciosunidad3.ejercicio3;

import java.util.Scanner;

public class TiendaLibros {

	String nombre;
	Libro [] catalogo;
	int posicionInsercion;
	
	public static double calcularTotalPrecios(Libro [] catalogo) {
		double total=0.0;
		
		for (int i=0;i<catalogo.length;i++) {
			if (catalogo[i]!=null) {
				total = total + catalogo[i].precio;
			}
		}
		return total;
	}
	
	public TiendaLibros(String nombre) {
		this.nombre=nombre;
		this.posicionInsercion=0;
		this.catalogo = new Libro[20];
	}
	
	public void agregarLibro(Libro lib) {
		if (this.posicionInsercion<=19) {
			this.catalogo[posicionInsercion]=lib;
			this.posicionInsercion++;
		}else {
			System.out.println("No se pueden agregar más libros");
		}
	}
	
	public void mostrarCatalogo() {
		for (int i=0;i<this.catalogo.length;i++) {
			if (this.catalogo[i]!=null) {
			 this.catalogo[i].mostrarLibro();
			}
			
		}
	}
	
	public void buscarLibro() {
		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduzca título (o parte) del libro: ");
		String buscado = teclado.nextLine();
		boolean exito=false;
		
		for (int i=0;i<this.catalogo.length;i++) {
			if (this.catalogo[i]!=null) {
			 if (this.catalogo[i].titulo.contains(buscado)) {
				 exito=true;
				 System.out.println("Resultado encontrado: ");
				 this.catalogo[i].mostrarLibro();
			 }
			}
		}
		if (!exito) {
			System.out.println("Ningún libro coincide con sus criterios de búsqueda.");
		}
		
		
		
	}
	
	
	
	
}
