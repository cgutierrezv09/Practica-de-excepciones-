package BibliotecaException;

public class MaterialNoDisponible extends Exception{

    private String codigoMaterial;

    //Constructor
    public MaterialNoDisponible(String mensaje){
        super(mensaje);
    }

    //constructor completo
    public MaterialNoDisponible(String mensaje, String codigoMaterial){
        super(mensaje);
        this.codigoMaterial=codigoMaterial;
    }

    public String getCodigoMaterial() {
        return codigoMaterial;
    }
}
