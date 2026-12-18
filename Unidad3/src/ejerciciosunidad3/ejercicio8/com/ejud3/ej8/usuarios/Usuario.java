package ejerciciosunidad3.ejercicio8.com.ejud3.ej8.usuarios;

import ejerciciosunidad3.ejercicio8.com.ejud3.ej8.biblioteca.Libro;

public class Usuario {
	
	private String dni;
	private String nombre;
	private String apellidos;
	
	public Usuario(String dni, String nombre, String apellidos) {
		System.out.println("Construyendo nuevo Usuario...");
		if (dniValido(dni))
			this.dni = dni;
		else
			System.out.println("El dni no es válido. No tiene la longitud adecuada.");
		this.nombre = nombre;
		this.apellidos = apellidos;
	}
	
	
	
	
	
	public String getDni() {
		return dni;
	}





	public void setDni(String dni) {
		if (dniValido(dni))
			this.dni = dni;
		else
			System.out.println("El nuevo dni proporcionado no es válido.");
		
	}


	public String getNombre() {
		return nombre;
	}

	public void solicitarPrestamoLibro(Libro lib) {
		
		if (lib.isDisponible()) {
			lib.setDisponible(false);
			System.out.println("Al usuario " + getNombre() + " " + getApellidos() + " se le ha prestado el libro " + lib.getTitulo());
		}else {
			System.out.println("Al usuario " + getNombre() + " " + getApellidos() + " no se le ha podido prestar el libro " + lib.getTitulo() + " porque ya estaba prestado.");
		}
		
	}
	
	public void devolverLibro(Libro lib) {
		
		if (!lib.isDisponible()) {
			lib.setDisponible(true);
			System.out.println("El usuario " + getNombre() + " " + getApellidos() + " ha devuelto el libro " + lib.getTitulo());
		}else {
			System.out.println("El usuario " + getNombre() + " " + getApellidos() + " ha intentado devolver un libro de título " + lib.getTitulo() + " que no tenía prestado.");
		}
		
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}





	public String getApellidos() {
		return apellidos;
	}





	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}





	private boolean dniValido(String dni) {
		boolean valido=false;
		if (dni.length()==9)
			valido=true;
		return valido;
	}
	
	
	
}
