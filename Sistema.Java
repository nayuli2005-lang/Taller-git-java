import java.util.Scanner;

public class Main {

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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un numero: ");
        int numero = sc.nextInt();

        System.out.println("El numero es: " + verificarNumero(numero));
        System.out.println("El signo del numero es: " + verificarSigno(numero));

        sc.close();
    }
}
