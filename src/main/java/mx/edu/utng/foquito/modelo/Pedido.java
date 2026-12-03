package mx.edu.utng.foquito.modelo;

// Fase 4 - Parte 1: heap de pedidos por prioridad
public class Pedido {
    int folio;        // orden de llegada
    String cliente;   // cliente o mesa
    String detalle;   // lo que se pidió
    int prioridad;    // 1 normal, 2 urgente, 3 muy urgente

    // Constructor del pedido
    public Pedido(int folio, String cliente, String detalle, int prioridad) {
        this.folio = folio;
        this.cliente = cliente;
        this.detalle = detalle;
        this.prioridad = prioridad;
    }

    // Mayor prioridad primero; si empatan, el que llegó antes
    public boolean vaAntesQue(Pedido otro) {
        if (prioridad != otro.prioridad) return prioridad > otro.prioridad;
        return folio < otro.folio;
    }

    // Texto para mostrar el pedido
    public String toString() {
        return "#" + folio + " " + cliente + " - " + detalle + " (prioridad " + prioridad + ")";
    }
}