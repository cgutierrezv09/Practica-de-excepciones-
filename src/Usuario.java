import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import BibliotecaException.MaximoPrestamos;
import BibliotecaException.MaterialNoEncontrado;
import BibliotecaException.MaterialNoDisponible;


public class Usuario {

    private int id;
    private String nombre;
    private List<Materiales> prestamos;

    private static final  int MAXIMO=3;

    public Usuario(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.prestamos = new ArrayList<>();
    }
    public void prestarMaterial(Materiales material)
            throws MaterialNoDisponible, MaximoPrestamos {

        if (prestamos.size() >= MAXIMO) {
            throw new MaximoPrestamos("El usuario: " +nombre+ "alcanzo el limite: " + id +  MAXIMO);
        }
        if (material instanceof Prestable){
            Prestable p= (Prestable) material;
            p.prestar();
            prestamos.add(material);
        }

    }

    public void devolverMaterial(Materiales material)
            throws MaterialNoEncontrado {


        if (!prestamos.contains(material)) {
            throw new MaterialNoEncontrado(
                    "El usuario " + nombre + " no tiene ese material.",
                    material.getId()
            );
        }

        if (material instanceof Prestable) {
            Prestable p = (Prestable) material;
            p.devolver();
            prestamos.remove(material);
        }
    }

    public int cantidadPrestamos(){

        return prestamos.size();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
}
