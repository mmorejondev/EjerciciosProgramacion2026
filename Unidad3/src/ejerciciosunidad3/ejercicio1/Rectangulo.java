package ejerciciosunidad3.ejercicio1;

public class Rectangulo {

	int alto;
	int ancho;
	
	public Rectangulo(int ancho, int alto) {
		this.ancho=ancho;
		this.alto=alto;
	}
	
	public Rectangulo() {}
	
	
	
	
	public int calcularArea() {
		return ancho*alto;
	}
	
	public int calcularPerimetro() {
		return 2*ancho + 2*alto;
	}
	
	
	
}
