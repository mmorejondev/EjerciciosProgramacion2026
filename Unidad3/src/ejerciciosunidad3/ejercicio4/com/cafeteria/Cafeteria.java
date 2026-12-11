package ejerciciosunidad3.ejercicio4.com.cafeteria;

public class Cafeteria {

	public Cafeteria() {
		
	}
	
	//NORMAL O GRANDE
	//EXPRESSO O AMERICANO
	//CON O SIN LECHE
	//CON O SIN AZUCAR
	
	public void hacerPedido(String tamanyo, String tipo, boolean leche, boolean azucar) {
		
		//Inicializamos el precio a tamaño normal expresso
		double precio=1.0f;
		
		if (tamanyo.equals("grande")) {
			precio=1.5f;
		}
				
		if (tipo.equals("americano")) {
			precio=precio*1.1f;
		}
		
		
		
		
		if (leche && azucar) {
			precio=precio*1.25f;
		}
		if (leche && !azucar) {
			precio = precio*1.2f;
		}
		if (!leche && azucar) {
			precio = precio*1.05f;
		}
				
		System.out.println("Recibo del pedido");
		System.out.println("===============================");
		System.out.println("Tamaño: Café " + tamanyo);
		System.out.println("Tipo de cafe: " + tipo);
		if (leche)
			System.out.println("Con leche.");
		else 
			System.out.println("Sin leche.");
		
		if (azucar)
			System.out.println("Con azúcar.");
		else
			System.out.println("Sin azúcar.");
		
		System.out.println("PRECIO: " + String.format("%.1f", precio) + "€.");
		
	}
	
}
