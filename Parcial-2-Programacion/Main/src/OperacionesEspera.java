public class OperacionesEspera {
    private Queue cola = new Queue();

    public void agregarUsuario(String nombre) {
        cola.enqueue(nombre);
    }

    public String verPrimero() {
        Object obj = cola.peek();
        return obj != null ? (String)obj : null;
    }

    public String entregarLibro() {
        Object obj = cola.dequeue();
        return obj != null ? (String)obj : null;
    }

    public boolean estaVacia() {
        return cola.estaVacia();
    }
}
