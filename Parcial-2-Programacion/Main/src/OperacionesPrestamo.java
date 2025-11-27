public class OperacionesPrestamo {
    private Stack pila = new Stack();

    public void registrarPrestamo(Prestamo p) { pila.push(p); }
    public Prestamo verUltimoPrestamo() {
        Object obj = pila.peek();
        return obj != null ? (Prestamo)obj : null;
    }
    public Prestamo deshacerUltimoPrestamo() {
        Object obj = pila.pop();
        return obj != null ? (Prestamo)obj : null;
    }
    public boolean estaVacia() { return pila.estaVacia(); }
}
