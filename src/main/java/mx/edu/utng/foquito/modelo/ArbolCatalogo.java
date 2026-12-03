package mx.edu.utng.foquito.modelo;

// Fase 1 - Parte 1: insertar y buscar en el catálogo
public class ArbolCatalogo {
    // Punto de entrada del árbol; null significa árbol vacío
    Nodo raiz;

    // padre == null significa que se inserta la raíz
    public boolean insertar(String padre, String nombre) {
        if (nombre.trim().isEmpty() || nombre.contains(";") || buscar(nombre) != null) {
            return false;
        }
        if (padre == null) {
            if (raiz != null) return false;
            raiz = new Nodo(nombre);
            return true;
        }
        Nodo p = buscar(padre);
        if (p == null) return false;
        p.agregarHijo(new Nodo(nombre));
        return true;
    }

    // Busca por nombre en todo el árbol, sin distinguir mayúsculas
    public Nodo buscar(String nombre) {
        return buscar(raiz, nombre);
    }

    // Parte recursiva de la búsqueda: revisa el nodo y después cada hijo
    private Nodo buscar(Nodo n, String nombre) {
        if (n == null) return null;
        if (n.nombre.equalsIgnoreCase(nombre)) return n;
        for (Nodo h = n.primerHijo; h != null; h = h.siguienteHermano) {
            Nodo encontrado = buscar(h, nombre);
            if (encontrado != null) return encontrado;
        }
        return null;
    }
}