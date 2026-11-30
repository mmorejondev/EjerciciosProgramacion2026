package operaciones.avanzadas;

public class OperacionesAvanzadas {

	public static float dividir(int a, int b) {
		float resultado=0.0f;
		if(b!=0) {
			resultado=(float)a/b;
		}else {
			resultado=Integer.MAX_VALUE;
		}
		
		return resultado;
	}
}
