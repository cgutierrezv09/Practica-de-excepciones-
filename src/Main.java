import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import BibliotecaException.*;

public class Main {

    public static BufferedReader entrada=new BufferedReader(new InputStreamReader(System.in));
    public static void crearBiblioteca()throws IOException{

        System.out.println("Ingresa un nombre para tu biblioteca");
        String nombre=entrada.readLine();

        Biblioteca biblioteca=new Biblioteca(nombre);

        System.out.println("Biblioteca creada: " +nombre);
    }

    public static void registarMaterial(Biblioteca biblio) throws IOException{

        System.out.println("===== Registro de materiales ====");
        System.out.println("Que material deseas registrar? \n 1. Libro  \n 2. Revista");
        int opccion=Integer.parseInt(entrada.readLine());

        switch (opccion){

            case 1:
                System.out.println("Ingrese el Id del libro");
                String id=entrada.readLine();

                System.out.println("Ingrese el nombre del libro");
                String nombre=entrada.readLine();

                System.out.println("Ingrese el autor del libro");
                String autor=entrada.readLine();

                System.out.println("Ingrese el isbn del libro");
                String isbn=entrada.readLine();

               Libro libro=new Libro(id,nombre,false,autor,isbn);
               biblio.registrarMaterial(libro);

                System.out.println("Libro registrado correctamente");

               break;

            case 2:
                System.out.println("Ingrese el Id de la revista");
                String idRevista=entrada.readLine();

                System.out.println("Ingrese el nombre de la revista");
                String nombreRevista=entrada.readLine();


                System.out.println("Ingrese el numero de la revista");
                int numRevista=Integer.parseInt(entrada.readLine());

                Revista revista=new Revista(idRevista,nombreRevista,false,numRevista);
                biblio.registrarMaterial(revista);

                System.out.println("Revista registrada correctamente");

                break;

            default:
                System.out.println("Opccion incorrecta");

        }
    }

    public static void registrarUsuarios(Biblioteca biblioteca) throws IOException{

        System.out.println("Ingrese su nombre");
        String nombre=entrada.readLine();

        System.out.println("Ingrese el id");
        int id=Integer.parseInt(entrada.readLine());

        if (biblioteca.existeUsuario(id)){
            System.out.println("Ya existe un usuario con ese id");
            return;
        }
        Usuario usuario=new Usuario(id,nombre);
        biblioteca.registrarUsuario(usuario);

    }

    public static void realizarPrestamo(Biblioteca biblioteca)throws IOException{

        System.out.println("Ingrese el coidgo del usuario");
        int idUsuario=Integer.parseInt(entrada.readLine());

        System.out.println("Ingrese el codigo del material a buscar ");
        String codigoMaterial=entrada.readLine();


        try {
            biblioteca.realizarPrestamo(idUsuario,codigoMaterial);

        }catch (MaterialNoDisponible e ){
            System.out.println( e.getMessage());
        }catch (UsuarioNoEncontrado e){
            System.out.println(e.getMessage());
        }catch (MaterialNoEncontrado e){
            System.out.println( e.getMessage());
        }catch (MaximoPrestamos e){
            System.out.println(e.getMessage());
        }
    }


    public static void realizarDevolucion(Biblioteca biblioteca)throws IOException{

        System.out.println("Ingrese el coidgo del usuario");
        int idUsuario=Integer.parseInt(entrada.readLine());

        System.out.println("Ingrese el codigo del material a buscar ");
        String codigoMaterial=entrada.readLine();


        try {
            biblioteca.realizarDevolucion(idUsuario,codigoMaterial);


        }catch (UsuarioNoEncontrado e){
            System.out.println(e.getMessage());
        }catch (MaterialNoEncontrado e){
            System.out.println(e.getMessage());
        }
    }
    public static void main(String[] args)throws IOException{



        System.out.println("Ingresa un nombre para tu biblioteca");
        String nombre = entrada.readLine();
        Biblioteca biblioteca = new Biblioteca(nombre);
        System.out.println(" Biblioteca creada: " + nombre);

        int opcion = 0;

        do {
            System.out.println("\n===== SISTEMA BIBLIOTECA =====");
            System.out.println("1. Registrar material");
            System.out.println("2. Registrar usuario");
            System.out.println("3. Realizar préstamo");
            System.out.println("4. Realizar devolución");
            System.out.println("5. Salir");
            System.out.println("Seleccione una opción: ");

            opcion = Integer.parseInt(entrada.readLine());

            switch (opcion) {
                case 1:
                    registarMaterial(biblioteca);
                    break;
                case 2:
                    registrarUsuarios(biblioteca);
                    break;
                case 3:
                    realizarPrestamo(biblioteca);
                    break;
                case 4:
                    realizarDevolucion(biblioteca);
                    break;
                case 5:
                    System.out.println(" Cerrando sistema...");
                    break;
                default:
                    System.out.println(" Opción incorrecta");
            }

        } while (opcion != 5);
    }
}
