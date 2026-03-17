import BibliotecaException.MaterialNoDisponible;

public interface Prestable {


    void prestar() throws MaterialNoDisponible;
    void devolver();
    boolean estaPrestado();
}
