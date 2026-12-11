package ejerciciosunidad3.ejercicio4.com.cafeteria;

public class Principal {

	public static void main(String[] args) {

		Cafeteria cafeteria = new Cafeteria();
		cafeteria.hacerPedido("normal", "expresso", false, false);
		cafeteria.hacerPedido("grande", "americano", true, true);
		
	}

}
