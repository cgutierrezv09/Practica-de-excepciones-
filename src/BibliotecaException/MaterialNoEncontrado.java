package BibliotecaException;

public class MaterialNoEncontrado extends Exception{

    private String codigoMaterial;

    //Constructor
    public MaterialNoEncontrado(String mensaje){
        super(mensaje);
    }

    //constructor completo
    public MaterialNoEncontrado(String mensaje, String codigoMaterial){
        super(mensaje);
        this.codigoMaterial=codigoMaterial;
    }

    public String getCodigoMaterial() {
        return codigoMaterial;
    }

}
