import java.util.Scanner;public class Main {

    // Método para verificar si un número es par o impar
    public static String verificarNumero(int numero) {
        if (numero % 2 == 0) {
            return "Par";
        } else {
            return "Impar";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int numero = sc.nextInt();

        System.out.println("El número es: " + verificarNumero(numero));

        sc.close();
    }
}