package mx.edu.utng.foquito.modelo;

// Fase 4 - Parte 1: heap de pedidos por prioridad
public class ColaPedidos {
    private Pedido[] heap = new Pedido[10]; // heap binario en un arreglo
    private int tamano = 0;                 // pedidos en espera
    private int ultimoFolio = 0;            // último folio usado

    // Crea un pedido con el siguiente folio y lo mete al heap
    public Pedido nuevo(String cliente, String detalle, int prioridad) {
        Pedido p = new Pedido(ultimoFolio + 1, cliente, detalle, prioridad);
        insertar(p);
        return p;
    }

    // Coloca el pedido al final y lo sube a su lugar
    public void insertar(Pedido p) {
        if (tamano == heap.length) crecer();
        heap[tamano] = p;
        subir(tamano);
        tamano++;
        ultimoFolio = Math.max(ultimoFolio, p.folio);
    }

    // Saca el más urgente; devuelve null si no hay pedidos
    public Pedido extraer() {
        if (tamano == 0) return null;
        Pedido primero = heap[0];
        tamano--;
        heap[0] = heap[tamano];
        heap[tamano] = null;
        bajar(0);
        return primero;
    }

    // Sube el pedido mientras vaya antes que su padre
    private void subir(int i) {
        while (i > 0) {
            int padre = (i - 1) / 2;
            if (!heap[i].vaAntesQue(heap[padre])) break;
            intercambiar(i, padre);
            i = padre;
        }
    }

    // Baja el pedido intercambiándolo con su mejor hijo
    private void bajar(int i) {
        while (2 * i + 1 < tamano) {
            int mejor = 2 * i + 1;               // hijo izquierdo
            int derecho = mejor + 1;
            if (derecho < tamano && heap[derecho].vaAntesQue(heap[mejor])) mejor = derecho;
            if (!heap[mejor].vaAntesQue(heap[i])) break;
            intercambiar(i, mejor);
            i = mejor;
        }
    }

    // Intercambia dos posiciones del arreglo
    private void intercambiar(int a, int b) {
        Pedido t = heap[a];
        heap[a] = heap[b];
        heap[b] = t;
    }

    // Duplica el arreglo cuando se llena
    private void crecer() {
        Pedido[] grande = new Pedido[heap.length * 2];
        for (int i = 0; i < heap.length; i++) grande[i] = heap[i];
        heap = grande;
    }

    // Cantidad de pedidos en espera
    public int tamano() { return tamano; }

    // Lee una posición sin sacarla
    public Pedido obtener(int i) { return heap[i]; }

    // Imprime el contenido del arreglo
    public void mostrar() {
        if (tamano == 0) System.out.println("(no hay pedidos)");
        for (int i = 0; i < tamano; i++) System.out.println("[" + i + "] " + heap[i]);
    }
}