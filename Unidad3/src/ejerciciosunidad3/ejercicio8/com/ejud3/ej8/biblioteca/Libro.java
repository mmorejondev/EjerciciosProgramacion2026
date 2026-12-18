package ejerciciosunidad3.ejercicio8.com.ejud3.ej8.biblioteca;

public class Libro {

	private String titulo;
	private String autor;
	private int anioPublicacion;
	private boolean disponible;
	
	public Libro(String titulo, String autor, int anioPublicacion) {
		
		System.out.println("Construyendo nuevo libro...");
		if (longitudValida(titulo))
			this.titulo = titulo;
		else
			System.out.println("Título no válido.");
		this.autor = autor;
		this.anioPublicacion = anioPublicacion;
		this.disponible=true;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		if (longitudValida(titulo)) {
			this.titulo=titulo;
		}else {
			System.out.println("Título no válido.");
		}
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getAnioPublicacion() {
		return anioPublicacion;
	}

	public void setAnioPublicacion(int anioPublicacion) {
		this.anioPublicacion = anioPublicacion;
	}

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}
	
	private boolean longitudValida(String nuevoTitulo) {
		boolean tituloValido=false;
		if (nuevoTitulo.length()>0 && nuevoTitulo.length()<=256)
			tituloValido=true;
	
		return tituloValido;
	}
	
	
	
	
}
