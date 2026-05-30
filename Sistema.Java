import java.util.Scanner;

public class Sistema {

    // Metodo para verificar si un numero es par o impar
    public static String verificarNumero(int numero) {
        if (numero % 2 == 0) {
            return "Par";
        } else {
            return "Impar";
        }
    }

    // Metodo para verificar si un numero es positivo, negativo o cero
    public static String verificarSigno(int numero) {
        if (numero > 0) {
            return "Positivo";
        } else if (numero < 0) {
            return "Negativo";
        } else {
            return "Cero";
        }
    }

    // Metodo simulado para validar usuario y contrasena
    public static boolean validarUsuario(String usuario, String contrasena) {
        String usuarioCorrecto = "Rodrigo";
        String contrasenaCorrecta = "Mor123";

        return usuario.equals(usuarioCorrecto) && contrasena.equals(contrasenaCorrecta);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese usuario: ");
        String usuario = sc.nextLine();

        System.out.print("Ingrese contrasena: ");
        String contrasena = sc.nextLine();

        if (!validarUsuario(usuario, contrasena)) {
            System.out.println("Usuario o contrasena incorrectos.");
            sc.close();
            return;
        }

        System.out.println("Acceso permitido.");

        System.out.print("Ingrese un numero: ");
        int numero = sc.nextInt();

        System.out.println("El numero es: " + verificarNumero(numero));
        System.out.println("El signo del numero es: " + verificarSigno(numero));

        sc.close();
    }
}
