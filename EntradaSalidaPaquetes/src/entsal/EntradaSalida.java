package entsal;

import java.util.Scanner;

public class EntradaSalida {
	/*
	* Escribe por pantalla la cadena pasada como parámetro
	* */
		public static void escribir(String cadena) {
			System.out.println(cadena);
		}
		
		public static void escribir(int numero) {
			System.out.println(numero);
		}
		
		public static void escribirSinSalto(String cadena) {
			System.out.print(cadena);
		}
		public static void escribirSinSalto(int numero) {
			System.out.print(numero);
		}
		public static String leerCadena() {
			String cadena;
			Scanner teclado=new Scanner(System.in);
			cadena=teclado.nextLine();
			return cadena;
			
		}
		public static int leerEntero() {
			int numero;
			Scanner teclado=new Scanner(System.in);
			numero=teclado.nextInt();
			return numero;
		}

}
