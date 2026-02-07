import java.util.Scanner;

public class ejercicio_3 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int n = 0;
        boolean valido = false;
        while (!valido){
            try{
                System.out.println("Ingresa un numero");
                n = sc.nextInt();
                if(n>= 1 && n <=10){
                    valido = true;
                } else {
                    System.out.println("Solo se aceptan números en un rango de 1 - 10");
                }
            } catch (Exception e){
                System.out.println("Error solo se aceptan números enteros");
            }
        }
        for(int i = 1; i<= 10; i++){
            System.out.println(n + " x " + i +" = " + n*i);
            }
        sc.close();
    }
}
//