import java.util.Scanner;

public class Euclides {

    // Máximo común divisor por el algoritmo de Euclides
    static int mcd(int a, int b) {
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return Math.abs(a);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Primer número: ");
        int a = sc.nextInt();
        System.out.print("Segundo número: ");
        int b = sc.nextInt();
        System.out.println("El MCD es: " + mcd(a, b));
        sc.close();
    }
}
