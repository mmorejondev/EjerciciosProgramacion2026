package ejerciciosunidad3.ejercicio5.com.ejercicio5;

public class Principal {

	public static void main(String[] args) {

		GestorEmpleados ge = new GestorEmpleados();
		
		ge.anadirEmpleado();
		ge.anadirEmpleado();
		ge.mostrarEmpleados();
		GestorEmpleados.mostrarTotalSalarios(ge.plantilla);
		
	}

}
