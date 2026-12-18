package ejerciciosunidad3.ejercicio7;

public class Principal {

	public static void main(String[] args) {

		CuentaBancaria cb = new CuentaBancaria();
		
		cb.setSaldo(1000);
		cb.setSaldo(-2000);
		cb.setSaldo(1000);
		cb.realizarTransaccion(500);
		cb.realizarTransaccion(-600);
		cb.realizarTransaccion(-2000);
		
		
		
	}

}
