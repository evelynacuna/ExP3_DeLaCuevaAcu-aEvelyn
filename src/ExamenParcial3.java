import java.util.Arrays;
import java.util.Scanner;

class Alumno {
	private String nombre;
	private byte edad;
	private int[] calSem;
	private double promSem;

	// Constructor vacio
	public Alumno() {

	}

	// Constructor
	public Alumno(String nombre, byte edad, int[] calSem) {
		this.nombre = nombre;
		this.edad = edad;
		this.calSem = calSem;
		promedio();
	}

	// Getters & Setters
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public byte getEdad() {
		return edad;
	}

	public void setEdad(byte edad) {
		this.edad = edad;
	}

	public int[] getCalSem() {
		return calSem;
	}

	public void setCalSem(int[] calSem) {
		this.calSem = calSem;
	}

	public double getPromSem() {
		return promSem;
	}

	public void setPromSem(double promSem) {
		this.promSem = promSem;
	}

	public double promedio() {

		int suma = 0;
		double promedio;
		for (int i = 0; i < calSem.length; i++) {
			suma += calSem[i];
		}

		promedio = (double) suma / calSem.length;
		return promedio;
	}

	@Override
	public String toString() {
		return "Nombre: " + nombre + 
				"\nEdad: " + edad + 
				"\nCalificacion del Semestre: " + Arrays.toString(calSem) + 
				"\nPromedio: " + promedio();
	}
	

}

public class ExamenParcial3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		Alumno al; 
		AnalisisDeDatos add = new AnalisisDeDatos();
		ArbolBinarioBusqueda abb = new ArbolBinarioBusqueda();
		
		Alumno[] arr = new Alumno[0];
		
		int opcion;
		do {
		System.out.println("====== MENU DE OPCIONES =====");
		System.out.println("1. Ingresar Alumno");
		System.out.println("2. Mostrar datos de los alumnos");
		System.out.println("3. Mostrar alumno por promedio indicado");
		System.out.println("4. Mostrar alumnos en rango de promedios ");
		System.out.println("5. Salir del programa");
		System.out.print("Elije una opcion: ");
		opcion = sc.nextInt();
		
		switch(opcion) {
		
		case 1:
			System.out.print("\nCuantos alumnos desea ingresar?: ");
			int cant = sc.nextInt();
			
			arr = new Alumno[cant];
			
			for (int i = 0; i<arr.length; i++) {
				System.out.println("\n------ ALUMNO " + (i+1) + " ------");
				System.out.print("Ingresar nombre: ");
				String name = sc.nextLine();
				sc.nextLine();
				System.out.print("Ingresar edad: ");
				byte age = sc.nextByte();
				System.out.print("Ingresar cantidad de calificaciones semestrales: ");
				int cant2 = sc.nextInt();
				
				int cal[] = new int [cant2];
				for(int j = 0; j<cant2;j++) {
					System.out.print("\nIngresar calificacion " + (j+1) + " :");
					cal[j] = sc.nextInt();
				}
				
				al = new Alumno (name,age,cal);
				abb.agregarAlumno(al);
			}
			break;
			
			case 2:
				abb.recorridoEnOrden(abb.raiz);	
				break;
				
			case 3: 
				System.out.println("Ingrese el promedio a buscar: ");
				double promedio = sc.nextDouble();
				
				add.mostrarPromedioIndicado(abb.raiz, promedio);
				break;
				
			case 4: 
				System.out.println("Ingrese el promedio 1: ");
				int  promedio1 = sc.nextInt();
				
				System.out.println("Ingrese el promedio 2: ");
				int  promedio2 = sc.nextInt();
				
				add.mostrarRangoPromedios(abb.raiz, promedio1, promedio2);
				break;
				
			case 5: 
				System.out.println("Saliendo del programa.....");
				break;
			
			default: 
				System.out.println("Opcion invalida, intenta otra vez");
			
		}
		
			
	}while(opcion != 5);
	}
}
