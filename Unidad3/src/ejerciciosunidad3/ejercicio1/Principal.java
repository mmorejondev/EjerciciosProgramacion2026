package ejerciciosunidad3.ejercicio1;

public class Principal {

	public static void main(String[] args) {

		Rectangulo r1 = new Rectangulo(7,5);
		
		int area=r1.calcularArea();
		System.out.println("Área: " + area);
		
		int perimetro = r1.calcularPerimetro();
		System.out.println("Perímetro: " + perimetro);
		
		
		
		
		
	}

}
