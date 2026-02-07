import java.util.Scanner;

public class ejercicio_4 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int cc = 0;
        while (true){
            try {
                System.out.print("¿Cuantas calificaiones desea ingresar? ");
                cc = sc.nextInt();
                if (cc>= 0 && cc<=10){
                    break;
                } else {
                    System.out.print("Solo se aceptan maximo 10 calificaciones");
                }
            } catch (Exception e) {
                System.out.print("Solo se valen calificaciones enteras");
            }
        }

        double[] calificaciones = new double[cc];
        double suma = 0;
        int aprob = 0;
        int reprob = 0;

        for (int i = 0 ; i<cc ; i++){
            while (true){
                try {
                    System.out.print("Ingrese la calificación " + (i + 1) + ": ");
                    calificaciones[i] = sc.nextDouble();
                    suma += calificaciones[i];

                    if (calificaciones[i] >= 70){
                        aprob++;
                    } else {
                        reprob++;
                    }
                    break;

                } catch (Exception e) {
                    System.out.print("ERROR Entrada no valida");
                }
            }
        }
        double promedio = suma / cc;
        System.out.println("Promedio: " + promedio);
        System.out.println("Aprobadas: " + aprob);
        System.out.println("Reprobadas: " + reprob);
        sc.close();
    }
    
}
//