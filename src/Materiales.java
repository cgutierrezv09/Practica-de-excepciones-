public abstract class Materiales {

    private String id;
    private String titulo;
    private boolean prestado;

    //constructor
    public Materiales(String id, String titulo, boolean prestado) {
        this.id = id;
        this.titulo = titulo;
        this.prestado = prestado;
    }

    //Getters

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isPrestado() {
        return prestado;
    }

    //setter

    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }
}
