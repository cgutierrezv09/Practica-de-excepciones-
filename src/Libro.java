import BibliotecaException.MaterialNoDisponible;

public class Libro extends Materiales implements Prestable{

    private String autor;
    private String isbn;

    public Libro(String id, String titulo, boolean prestado, String autor, String isbn) {
        super(id, titulo, prestado);
        this.autor = autor;
        this.isbn = isbn;
    }

    @Override
    public void prestar() throws MaterialNoDisponible {
        if (estaPrestado()){
            throw new MaterialNoDisponible("El libro: " + getTitulo()+ " ya esta prestado. " + getId());
        }

        setPrestado(true);
        System.out.println("Libro prestado: " +getTitulo());
    }

    @Override
    public void devolver() {
        setPrestado(false);
        System.out.println("Libro devuelto: " + getTitulo());

    }

    @Override
    public boolean estaPrestado() {
        return super.isPrestado();
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }
}
