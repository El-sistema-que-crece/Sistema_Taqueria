package mx.edu.utng.foquito.modelo;

// Fase 1 - Parte 1: nodo del árbol N-ario
public class Nodo {
    String nombre;         // categoría o producto
    double precio;         // 0 en categorías o sin precio capturado
    Nodo padre;            // nodo de arriba
    Nodo primerHijo;       // inicio de la lista de hijos
    Nodo siguienteHermano; // siguiente elemento de esa lista

    // Crea un nodo suelto, todavía sin padre ni hijos
    public Nodo(String nombre) {
        this.nombre = nombre;
    }

    // Agrega un hijo al final de la lista de hijos
    public void agregarHijo(Nodo hijo) {
        hijo.padre = this;
        if (primerHijo == null) {
            primerHijo = hijo;
            return;
        }
        Nodo actual = primerHijo;
        while (actual.siguienteHermano != null) {
            actual = actual.siguienteHermano;
        }
        actual.siguienteHermano = hijo;
    }
}