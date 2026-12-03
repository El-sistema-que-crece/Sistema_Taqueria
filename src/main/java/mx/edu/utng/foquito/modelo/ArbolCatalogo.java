package mx.edu.utng.foquito.modelo;

// Fase 1 - Parte 2: altura, conteos y conceptos del árbol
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

    // Altura en aristas: árbol vacío = -1, un solo nodo = 0
    public int altura() {
        return altura(raiz);
    }

    // La altura de un nodo es 1 + la altura de su hijo más alto
    private int altura(Nodo n) {
        if (n == null) return -1;
        int mayor = -1;
        for (Nodo h = n.primerHijo; h != null; h = h.siguienteHermano) {
            mayor = Math.max(mayor, altura(h));
        }
        return mayor + 1;
    }

    // Total de nodos del árbol
    public int contarNodos() {
        return contarNodos(raiz);
    }

    // Cuenta el nodo actual y suma los de cada subárbol
    private int contarNodos(Nodo n) {
        if (n == null) return 0;
        int total = 1;
        for (Nodo h = n.primerHijo; h != null; h = h.siguienteHermano) {
            total += contarNodos(h);
        }
        return total;
    }

    // Total de hojas (nodos sin hijos)
    public int contarHojas() {
        return contarHojas(raiz);
    }

    // Si no tiene hijos vale 1; si tiene, suma las hojas de sus hijos
    private int contarHojas(Nodo n) {
        if (n == null) return 0;
        if (n.primerHijo == null) return 1;
        int total = 0;
        for (Nodo h = n.primerHijo; h != null; h = h.siguienteHermano) {
            total += contarHojas(h);
        }
        return total;
    }

    // Muestra los conceptos de un nodo: padre, hijos, hermanos, nivel, grado, hoja y subárbol
    public String describir(String nombre) {
        Nodo n = buscar(nombre);
        if (n == null) return "No existe: " + nombre;
        int nivel = 0;
        for (Nodo p = n.padre; p != null; p = p.padre) nivel++;

        int grado = 0;
        String hijos = "";
        for (Nodo h = n.primerHijo; h != null; h = h.siguienteHermano) {
            grado++;
            hijos += "[" + h.nombre + "] ";
        }
        String hermanos = "";
        if (n.padre != null) {
            for (Nodo h = n.padre.primerHijo; h != null; h = h.siguienteHermano) {
                if (h != n) hermanos += "[" + h.nombre + "] ";
            }
        }
        StringBuilder sub = new StringBuilder();
        listarSubarbol(n, "    ", sub);
        return "Nodo: " + n.nombre
                + "\nPadre: " + (n.padre == null ? "ninguno (es la raíz)" : n.padre.nombre)
                + "\nHijos: " + hijos
                + "\nHermanos: " + hermanos
                + "\nNivel: " + nivel + "   Grado: " + grado + "   ¿Hoja?: " + (grado == 0 ? "sí" : "no")
                + "\nSubárbol:\n" + sub;
    }

    // Lista el nodo y todos sus descendientes (su subárbol)
    private void listarSubarbol(Nodo n, String sangria, StringBuilder sb) {
        sb.append(sangria).append(n.nombre).append("\n");
        for (Nodo h = n.primerHijo; h != null; h = h.siguienteHermano) listarSubarbol(h, sangria + "    ", sb);
    }
}