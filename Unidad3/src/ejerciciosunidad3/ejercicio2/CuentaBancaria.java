package ejerciciosunidad3.ejercicio2;

public class CuentaBancaria {

	double saldo;
	String titular;
	
	public CuentaBancaria(String titular, double saldo) {
		this.titular=titular;
		this.saldo=saldo;
	}
	
	public void depositar(double cantidad) {
		this.saldo=this.saldo + cantidad;
	}
	
	public void retirar(double cantidad) {
		if (cantidad<=this.saldo) {
			this.saldo = this.saldo - cantidad;
		}
	}
	
	public void mostrarEstado() {
		System.out.println("Resumen de cuenta");
		System.out.println("=======================");
		System.out.println("Titular: " + this.titular);
		System.out.println("Saldo disponible: " + this.saldo);
	}
	
}
