import java.util.Scanner;

public class AnalisisDeDatos {
	Scanner sc = new Scanner (System.in);
	
	ArbolBinarioBusqueda abb = new ArbolBinarioBusqueda();
	public void mostrarInformacion() {
		abb.recorridoEnOrden(abb.raiz);
		}
		
	
	
	public void mostrarPromedioIndicado(NodoArbol nuevoNodo,double prom) {
		
		if(nuevoNodo != null ) {
			mostrarPromedioIndicado(nuevoNodo.getNoIzquierdo(), prom);

			if(Math.abs(nuevoNodo.getDato().promedio() - prom) < 0.01) {
				
				System.out.println(nuevoNodo.getDato().toString());
				
			}
			mostrarPromedioIndicado(nuevoNodo.getNodoDerecho(), prom);
		}
		
	}
	
	public void mostrarRangoPromedios(NodoArbol nuevoNodo, double prom1, double prom2) {
		if(nuevoNodo != null) {
			mostrarRangoPromedios(nuevoNodo.getNoIzquierdo(), prom1, prom2);
		if(nuevoNodo.getDato().promedio() >= prom1 && nuevoNodo.getDato().promedio()<= prom2) {
			System.out.println(nuevoNodo.getDato().toString());
		}
		mostrarRangoPromedios(nuevoNodo.getNodoDerecho(), prom1, prom2);
	}
}
}
