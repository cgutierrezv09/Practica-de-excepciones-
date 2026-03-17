package BibliotecaException;

public class UsuarioNoEncontrado extends  Exception{

    private int idUsuario;

    public UsuarioNoEncontrado(String mensaje){
        super(mensaje);

    }

    public UsuarioNoEncontrado(String mensaje, int idUsuario){
        super(mensaje);
        this.idUsuario=idUsuario;
    }

    public int getIdUsuario() {
        return idUsuario;
    }
}
