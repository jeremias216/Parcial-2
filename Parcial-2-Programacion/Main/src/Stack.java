public class Stack {
    private Nodo tope;

    public void push(Object dato) {
        Nodo n = new Nodo(dato);
        n.siguiente = tope;
        tope = n;
    }

    public Object pop() {
        if (tope == null) return null;
        Object d = tope.dato;
        tope = tope.siguiente;
        return d;
    }

    public Object peek() {
        return tope != null ? tope.dato : null;
    }

    public boolean estaVacia() { return tope == null; }

    public Nodo getTope() { return tope; }
}
