import java.util.Scanner;

public class ejercicio_2 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Hola, ingresa tu nombre: ");
        String nombre = sc.next();
        System.out.print("Ingresa tu edad: ");
        int edad = sc.nextInt();
        if (edad < 13) {
            System.out.println("Hola " + nombre + ", eres un Niño :D");
        }else if (edad >= 13 && edad <= 17) {
            System.out.println("Hola " + nombre + ", eres un Adolecente :D");
        }else if (edad >= 18 && edad <= 64) {
            System.out.println("Hola " + nombre + ", eres un Adulto :D");
        } else {
            System.out.println("Hola " + nombre + ", eres un Adulto mayor :D");
        }
        sc.close();
    }
}
//