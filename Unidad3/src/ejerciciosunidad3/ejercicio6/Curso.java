package ejerciciosunidad3.ejercicio6;

public class Curso {

	private String nombreCurso;
	private Estudiante [] estudiantes;
	private int cantidadAprobados;
	private int cantidadSuspensos;
	private final int cantidadEstudiantes=10;
	private int posicionInsercion;
	
	public Curso(String nombre) {
		this.nombreCurso=nombre;
		this.estudiantes=new Estudiante[cantidadEstudiantes];
		this.cantidadAprobados=0;
		this.posicionInsercion=0;
	}

	public int getCantidadEstudiantes() {
		return this.cantidadEstudiantes;
	}
	
	public Estudiante[] getEstudiantes() {
		return this.estudiantes;
	}

	public int getCantidadAprobados() {
		return this.cantidadAprobados;
	}
	
	public String getNombre() {
		return this.nombreCurso;
	}
	
	public void agregarEstudiante(Estudiante e) {
		if (this.posicionInsercion<this.cantidadEstudiantes) {
			this.estudiantes[this.posicionInsercion]=e;
			this.posicionInsercion++;
			if (e.getCalificacion()>=5.0)
				this.cantidadAprobados++;
			else
				this.cantidadSuspensos++;
		}else {
			System.out.println("ERROR: El curso está completo. No se pueden agregar más estudiantes.");
		}
		
	}
	
	private int contarSuspensos() {
		return this.cantidadSuspensos;
	}
	
	public void mostrarInformacionEstudiantes() {
		System.out.println("Curso: " + this.nombreCurso);
		for (int i=0;i<this.cantidadEstudiantes;i++) {
			if (this.estudiantes[i]!=null)
				this.estudiantes[i].mostrarInformacion();
		}
		System.out.println("Cantidad de aprobados: " + this.cantidadAprobados);
		System.out.println("Cantidad de suspensos: " + contarSuspensos());
		
	}
	
	
	
	
}
