import BibliotecaException.MaterialNoDisponible;

public class Revista extends Materiales implements Prestable {

    private int numero;

    public Revista(String id, String titulo, boolean prestado, int numero) {
        super(id, titulo, prestado);
        this.numero=numero;
    }

    @Override
    public void prestar() throws MaterialNoDisponible {
        if (estaPrestado()){
            throw new MaterialNoDisponible("La revista: " +getTitulo()+ " ya esta prestada " + getId());
        }

        setPrestado(true);
        System.out.println("Revista prestada: " + getTitulo());
    }

    @Override
    public void devolver() {

        setPrestado(false);
        System.out.println("Libro devuelto: "+ getTitulo());
    }

    @Override
    public boolean estaPrestado() {
        return false;
    }

    public int getNumero() {
        return numero;
    }
}
