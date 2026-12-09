package ejerciciosunidad3.ejercicio3;

public class Libro {

	String titulo;
	String autor;
	double precio;
	
	public Libro(String titulo, String autor, double precio) {
		this.titulo = titulo;
		this.autor = autor;
		this.precio = precio;
	}
	
	public void mostrarLibro() {
		System.out.println("______________________________________________");
		System.out.println("Título: " + this.titulo);
		System.out.println("Autor: " + this.autor);
		System.out.println("Precio: " + this.precio);
	}
	
	
}
