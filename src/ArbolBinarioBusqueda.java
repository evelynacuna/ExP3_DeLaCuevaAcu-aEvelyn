
public class ArbolBinarioBusqueda {
	
	NodoArbol raiz;
	
	//Crear 
	
	
	public ArbolBinarioBusqueda() {
		raiz = null;
	}
	
	public NodoArbol getRaiz() {
		return raiz;
	}

	public void setRaiz(NodoArbol raiz) {
		this.raiz = raiz;
	}

	public void agregarAlumno(Alumno alumno) {
		
		NodoArbol nuevoAlumno = new NodoArbol(alumno);
		
		if(raiz==null) {
			raiz = nuevoAlumno;
		}else {
			
			NodoArbol nodoPadre;
			NodoArbol nodoActual = raiz;
			
			while(nodoActual != null) {
				nodoPadre = nodoActual;
				
				if(alumno.promedio() < nodoActual.getDato().getPromSem()) {
					nodoActual = nodoActual.getNoIzquierdo();
					
					if(nodoActual == null) {
						nodoPadre.setNoIzquierdo(nuevoAlumno);
						return;
					}
				}else {
						nodoActual = nodoActual.getNodoDerecho();
						
						if(nodoActual == null) {
							nodoPadre.setNodoDerecho(nuevoAlumno);
							return;
						}
					}
				}
			}
		
	}
	
	public void recorridoEnOrden(NodoArbol raiz) {
		if(raiz != null) {
			recorridoEnOrden(raiz.getNoIzquierdo());
			System.out.println(raiz.getDato());
			recorridoEnOrden(raiz.getNodoDerecho());
		}
	}
	
	
	
}
