public class Tarea1_ListaEnlazada {
    private Nodo head;
    private int size;

    public Tarea1_ListaEnlazada() {
        head = null;
        size = 0;
    }

    public void agregar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (head == null) head = nuevo;
        else {
            Nodo actual = head;
            while (actual.siguiente != null) actual = actual.siguiente;
            actual.siguiente = nuevo;
        }
        size++;
    }

    public Object obtener(int index) {
        if (index < 0 || index >= size) return null;
        Nodo actual = head;
        int pos = 0;
        while (actual != null) {
            if (pos == index) return actual.dato;
            actual = actual.siguiente;
            pos++;
        }
        return null;
    }

    public void eliminar(Object dato) {
        if (head == null) return;
        if (head.dato.equals(dato)) {
            head = head.siguiente;
            size--;
            return;
        }
        Nodo actual = head;
        while (actual.siguiente != null) {
            if (actual.siguiente.dato.equals(dato)) {
                actual.siguiente = actual.siguiente.siguiente;
                size--;
                return;
            }
            actual = actual.siguiente;
        }
    }

    public void eliminarTodos() {
        head = null;
        size = 0;
    }

    public boolean contiene(Object dato) {
        Nodo actual = head;
        while (actual != null) {
            if (actual.dato.equals(dato)) return true;
            actual = actual.siguiente;
        }
        return false;
    }

    public int tamaño() {
        return size;
    }

    public boolean estaVacia() {
        return size == 0;
    }
}
