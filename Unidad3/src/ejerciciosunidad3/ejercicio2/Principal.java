package ejerciciosunidad3.ejercicio2;

public class Principal {

	public static void main(String[] args) {

		CuentaBancaria c1 = new CuentaBancaria("José Martínez Castaño",1000.0);
		
		c1.depositar(100);
		c1.mostrarEstado();
		c1.retirar(500);
		c1.mostrarEstado();
		c1.retirar(2000);
		c1.mostrarEstado();
		
	}

}
