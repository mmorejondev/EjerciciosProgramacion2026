package com.repasotarde;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio716 {

	public static void main(String[] args) {

		final int FILAS = 6;
		final int COLUMNAS = 4;
		
		int [][] numeros = new int [FILAS][COLUMNAS];
		Scanner teclado = new Scanner(System.in);
		Random generador = new Random();
		
		//Completamos el array con números aleatorios del 1 al 99
		
		for (int fila=0; fila<numeros.length; fila++) {
			
			for (int columna=0;columna<numeros[fila].length;columna++) {
				
				numeros[fila][columna] = generador.nextInt(1, 100);
				
			}
		}
		
		for (int fila=0; fila<FILAS; fila++) {
			
			for (int columna=0;columna<COLUMNAS;columna++) {
				
				if (numeros[fila][columna]<10) 
					System.out.print("[ " + numeros[fila][columna] + "]");
				else
					System.out.print("[" + numeros[fila][columna] + "]");
			}
			System.out.println();
			
		}
		
		System.out.println("Introduzca número a buscar: ");
		int buscado=teclado.nextInt();
		
		boolean encontrado=false;
		
		for (int fila=0; fila<FILAS; fila++) {
			
			for (int columna=0;columna<COLUMNAS;columna++) {
				if (numeros[fila][columna]==buscado) {
					System.out.println("Numero encontrado en fila " + fila + " y columna " + columna);
					encontrado=true;
				}
				
			}
		}
		
		//Hemos terminado la búsqueda
		if (!encontrado) {
			System.out.println("Número no encontrado");
		}
		
		
		
		
		
		
	
	}

}
