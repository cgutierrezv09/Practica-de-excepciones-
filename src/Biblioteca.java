import java.util.ArrayList;
import java.util.List;
import BibliotecaException.*;

public class Biblioteca {

    private List<Materiales> materiales;
    private List<Usuario> usuarios;
    private String nombre;

    public Biblioteca(String nombre) {
        this.materiales = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.nombre=nombre;

    }

    public boolean existeUsuario(int id) {
        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return true;
            }
        }
        return false;
    }

    public void registrarMaterial(Materiales material){
        materiales.add(material);
        System.out.println("Material registrado : " +material.getTitulo());
    }

    public void registrarUsuario(Usuario usuario){
        usuarios.add(usuario);
        System.out.println("Usuario registrado correctamente: " +usuario.getNombre());
    }

    public Usuario buscarUsuario(int id)
            throws UsuarioNoEncontrado {

        for (Usuario u : usuarios) {
            if (u.getId() == id) {
                return u;
            }
        }
        throw new UsuarioNoEncontrado(
                "Usuario con id: " + id + " no ha sido encontrado.", id);
    }

    public Materiales buscarMaterial(String codigoMaterial)
            throws MaterialNoEncontrado {

        for (Materiales m : materiales) {
            if (m.getId().equals(codigoMaterial)) {
                return m;
            }
        }
        // Si no encontró nada
        throw new MaterialNoEncontrado(
                "Material con código " + codigoMaterial + " no encontrado.",
                codigoMaterial
        );
    }

    public void realizarPrestamo(int idUsuario, String codigoMaterial)
            throws UsuarioNoEncontrado, MaterialNoEncontrado,
            MaterialNoDisponible, MaximoPrestamos {


        Usuario usuario   = buscarUsuario(idUsuario);
        Materiales material = buscarMaterial(codigoMaterial);


        usuario.prestarMaterial(material);

        System.out.println(" Préstamo realizado: "
                + usuario.getNombre() + " → " + material.getTitulo());
    }


    public void realizarDevolucion(int idUsuario, String codigoMaterial)
            throws UsuarioNoEncontrado, MaterialNoEncontrado {

        Usuario usuario   = buscarUsuario(idUsuario);
        Materiales material = buscarMaterial(codigoMaterial);

        usuario.devolverMaterial(material);

        System.out.println(" Devolución realizada: "
                + usuario.getNombre() + " → " + material.getTitulo());
    }
}


