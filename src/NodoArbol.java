
public class NodoArbol {
	private NodoArbol noIzquierdo;
	private Alumno dato;
	private NodoArbol nodoDerecho;

	public NodoArbol(Alumno dato) {
		this.noIzquierdo = null;
		this.dato = dato;
		this.nodoDerecho = null;
	}

	// Getters & Setters
	public NodoArbol getNoIzquierdo() {
		return noIzquierdo;
	}

	public void setNoIzquierdo(NodoArbol noIzquierdo) {
		this.noIzquierdo = noIzquierdo;
	}

	public Alumno getDato() {
		return dato;
	}

	public void setDato(Alumno dato) {
		this.dato = dato;
	}

	public NodoArbol getNodoDerecho() {
		return nodoDerecho;
	}

	public void setNodoDerecho(NodoArbol nodoDerecho) {
		this.nodoDerecho = nodoDerecho;
	}

	@Override
	public String toString() {
		return "NodoArbol [noIzquierdo=" + noIzquierdo + ", dato=" + dato + ", nodoDerecho=" + nodoDerecho + "]";
	}
}
