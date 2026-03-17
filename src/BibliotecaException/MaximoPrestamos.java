package BibliotecaException;

public class MaximoPrestamos extends Exception{

    private int idUsario;
    private int maximoPermitido;

    public MaximoPrestamos(String mensaje){
        super(mensaje);
    }

    public MaximoPrestamos(String mensaje, int idUsario, int maximoPermitido){
        super(mensaje);
        this.idUsario=idUsario;
        this.maximoPermitido=maximoPermitido;
    }

    public int getIdUsario() {
        return idUsario;
    }

    public int getMaximoPermitido() {
        return maximoPermitido;
    }
}
