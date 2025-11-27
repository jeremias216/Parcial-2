public class Main {
    public static void main(String[] args) {

        Tarea1_ListaEnlazada lista = new Tarea1_ListaEnlazada();
        lista.agregar("A");
        lista.agregar("B");
        lista.agregar("C");
        System.out.println("obtener 0: " + lista.obtener(0));
        System.out.println("contiene B: " + lista.contiene("B"));
        lista.eliminar("B");
        System.out.println("tamaño: " + lista.tamaño());
        lista.eliminarTodos();
        System.out.println("esta vacia: " + lista.estaVacia());

        OperacionesPrestamo ops = new OperacionesPrestamo();
        Prestamo p1 = new Prestamo("Juan","Libro A","2025-11-26");
        Prestamo p2 = new Prestamo("Ana","Libro B","2025-11-26");
        ops.registrarPrestamo(p1);
        ops.registrarPrestamo(p2);
        System.out.println("ultimo prestamo: " + ops.verUltimoPrestamo());
        System.out.println("deshacer: " + ops.deshacerUltimoPrestamo());
        System.out.println("ultimo ahora: " + ops.verUltimoPrestamo());

        OperacionesEspera espera = new OperacionesEspera();
        espera.agregarUsuario("Carlos");
        espera.agregarUsuario("Lucia");
        System.out.println("primero en espera: " + espera.verPrimero());
        System.out.println("entregar libro a: " + espera.entregarLibro());
        System.out.println("primero ahora: " + espera.verPrimero());

        Library lib = new Library("Central");
        Book b1 = new Book("El Quijote","111","Cervantes",1605);
        Book b2 = new Book("1984","222","Orwell",1949);
        lib.addBook(b1);
        lib.addBook(b2);
        b1.lend();
        System.out.println(lib.getStatistics());
    }
}
