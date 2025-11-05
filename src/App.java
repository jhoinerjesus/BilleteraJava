import java.util.Scanner;
import controller.UsuarioController;
import view.UsuarioView;
import model.Usuario;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UsuarioController usuarioController = new UsuarioController();
        UsuarioView usuarioView = new UsuarioView();

        int opcion = 0;

        do {
            usuarioView.menuPrincipal();
            System.out.print("Seleccione una opcion ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch(opcion){
                case 1:
                    // Iniciar Sesión
                    System.out.print("Numero de celular: ");
                    String numero = sc.nextLine();
                    System.out.print("Contraseña: ");
                    String clave = sc.nextLine();

                    Usuario u = usuarioController.iniciarSesion(clave, numero);

                    if(u != null){
                        System.out.println("\nSesion iniciada correctamente.");
                    } else {
                        System.out.println("\nNumero o contraseña incorrectos.");
                    }
                break;

                case 2:
                    // Registrar Usuario
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Numero de celular: ");
                    String nuevoNumero = sc.nextLine();
                    System.out.println("Apellidos: ");
                    String apellidos = sc.nextLine();
                    System.out.print("Contraseña: ");
                    String nuevaClave = sc.nextLine();

                    Usuario nuevoUsuario = new Usuario(nuevoNumero, nombre, apellidos, nuevaClave);

                    usuarioController.agregarUsuario(nuevoUsuario);

                    System.out.println("\nUsuario registrado exitosamente.");
                break;

                case 3:
                    System.out.println("\nSaliendo...");
                break;

                default:
                    System.out.println("\nOpcion no valida");
            }

        } while(opcion != 3);
    }
}
