package ejemplosclases;

public class CuentaBancaria {

	private double saldo;

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		if (saldo>0)
			this.saldo = saldo;
		else
			System.out.println("No se permite establecer una cantidad negativa.");
	} 
	
	
}
