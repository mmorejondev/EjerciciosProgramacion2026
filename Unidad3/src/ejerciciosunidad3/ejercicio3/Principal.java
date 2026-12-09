package ejerciciosunidad3.ejercicio3;

public class Principal {

	public static void main(String[] args) {

		Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez", 19.95);
        Libro libro2 = new Libro("El Quijote", "Miguel de Cervantes", 24.50);
        Libro libro3 = new Libro("1984", "George Orwell", 14.90);
        Libro libro4 = new Libro("La sombra del viento", "Carlos Ruiz Zafón", 21.00);
        Libro libro5 = new Libro("El principito", "Antoine de Saint-Exupéry", 12.75);
        Libro libro6 = new Libro("Rayuela", "Julio Cortázar", 18.20);
			
		TiendaLibros tienda = new TiendaLibros("La Casa del Libro");
		tienda.agregarLibro(libro1);
		tienda.agregarLibro(libro2);
		tienda.agregarLibro(libro3);
		tienda.agregarLibro(libro4);
		tienda.agregarLibro(libro5);
		tienda.agregarLibro(libro6);
		
		tienda.mostrarCatalogo();
		
		tienda.buscarLibro();
		
		double total=TiendaLibros.calcularTotalPrecios(tienda.catalogo);
		System.out.println("El total es: " + total);
		
	}

}
