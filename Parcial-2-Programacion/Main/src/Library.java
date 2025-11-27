public class Library {
    private Tarea1_ListaEnlazada books;

    public Library(String name) {
        books = new Tarea1_ListaEnlazada();
    }

    public void addBook(Book b) { books.agregar(b); }
    public void removeBook(Book b) { books.eliminar(b); }

    public Book findBookByIsbn(String isbn) {
        for (int i=0;i<books.tamaño();i++){
            Book b = (Book)books.obtener(i);
            if (b.getIsbn().equalsIgnoreCase(isbn)) return b;
        }
        return null;
    }

    public Tarea1_ListaEnlazada findBooksByTitle(String title) {
        Tarea1_ListaEnlazada res = new Tarea1_ListaEnlazada();
        for (int i=0;i<books.tamaño();i++){
            Book b = (Book)books.obtener(i);
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) res.agregar(b);
        }
        return res;
    }

    public Tarea1_ListaEnlazada findBooksByAuthor(String author) {
        Tarea1_ListaEnlazada res = new Tarea1_ListaEnlazada();
        for (int i=0;i<books.tamaño();i++){
            Book b = (Book)books.obtener(i);
            if (b.getAuthor().toLowerCase().contains(author.toLowerCase())) res.agregar(b);
        }
        return res;
    }

    public Tarea1_ListaEnlazada getAvailableBooks() {
        Tarea1_ListaEnlazada res = new Tarea1_ListaEnlazada();
        for (int i=0;i<books.tamaño();i++){
            Book b = (Book)books.obtener(i);
            if (b.isAvailable()) res.agregar(b);
        }
        return res;
    }

    public Tarea1_ListaEnlazada getLoanedBooks() {
        Tarea1_ListaEnlazada res = new Tarea1_ListaEnlazada();
        for (int i=0;i<books.tamaño();i++){
            Book b = (Book)books.obtener(i);
            if (!b.isAvailable()) res.agregar(b);
        }
        return res;
    }

    public String getStatistics() {
        int total = books.tamaño();
        int available = getAvailableBooks().tamaño();
        int loaned = total - available;
        return "Total: " + total + ", Disponibles: " + available + ", Prestados: " + loaned;
    }
}
