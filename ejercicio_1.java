import java.util.Scanner;

public class ejercicio_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Ingresa el primer número: ");
            int num1 = sc.nextInt();
            System.out.print("Ingresa el segundo número: ");
            int num2 = sc.nextInt();
            int suma = num1 + num2;
            System.out.println("La suma de " + num1 + " y " + num2 +  " es: " +suma);
        } catch (Exception e) {
            System.out.println("ERROR Por Favor Ingresa Números Enteros");
        }
        sc.close();
    }
}
//
