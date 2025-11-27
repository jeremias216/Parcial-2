public class Queue {
    private Nodo frente;
    private Nodo fin;

    public void enqueue(Object dato) {
        Nodo n = new Nodo(dato);
        if (fin == null) {
            frente = n;
            fin = n;
        } else {
            fin.siguiente = n;
            fin = n;
        }
    }

    public Object dequeue() {
        if (frente == null) return null;
        Object d = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        return d;
    }

    public Object peek() { return frente != null ? frente.dato : null; }
    public boolean estaVacia() { return frente == null; }
}
