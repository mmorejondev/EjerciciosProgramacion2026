package principal;

import operaciones.avanzadas.OperacionesAvanzadas;
import operaciones.basicas.OperacionesBasicas;

public class ProgramaPricipal {

	public static void main(String[] args) {

		int suma=OperacionesBasicas.sumar(4, 3);
		System.out.println("La suma es: " + suma);
		float division=OperacionesAvanzadas.dividir(6, 0);
		System.out.println("La división es: " + division);
	}

}
