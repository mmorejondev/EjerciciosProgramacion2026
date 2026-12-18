package ejerciciosunidad3.ejercicio7;

public class CuentaBancaria {
	
	private double saldo;

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double nuevoSaldo) {
		if (nuevoSaldo>=0)
			this.saldo = nuevoSaldo;
		else 
			System.out.println("ERROR: El saldo no puede ser negativo.");
	}
	
	public void realizarTransaccion(double monto) {
		//en caso de retirada, monto negativo
		if (monto<0) {
			//convertir el monto en positivo
			monto=monto*-1;
			if (this.getSaldo()>=monto) {
				this.setSaldo(this.getSaldo()-monto);
				System.out.println("Operación llevada a cabo con éxito. Saldo actual: " + this.getSaldo());
			}
			else
				System.out.println("ERROR: El monto es superior al saldo.");
		}else { //en caso de ingreso, monto positivo
			
			this.setSaldo(this.getSaldo()+monto);
			System.out.println("Operación llevada a cabo con éxito. Saldo actual: " + this.getSaldo());

		}
	}
	
	
}
