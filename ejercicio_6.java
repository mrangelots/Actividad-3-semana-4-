import java.util.Scanner;

public class ejercicio_6 {
    public static boolean metodo_ordenado (int[] arreglo){
        for (int i = 1 ; i < arreglo.length; i++ ){
            if (arreglo[i] < arreglo[ i - 1]){
                return false;
            }
        }

        return true;

    }

    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("¿Cuantos números desea agregar? ");
        int n = sc.nextInt();
        int[] numeros = new int[n];

        for (int i = 0 ; i < n ; i++){
            System.out.println("Número " + (i + 1 ) + ":");
            numeros[i] = sc.nextInt();
        }

        if (metodo_ordenado(numeros)) {
            System.out.println("El arreglo esta ordenado de forma acendente");
        } else {
            System.out.println("El arreglo no esta ordenado");
            
        }
        sc.close();
    }
}
//