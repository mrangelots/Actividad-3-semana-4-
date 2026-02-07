import java.util.Scanner;

public class ejercicio_5 {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa una palabra: ");
        String palabra = sc.nextLine().toLowerCase();
        int vocales = 0;
        int consonantes = 0;
        
        for(int i = 0 ; i < palabra.length(); i++){
            char c = palabra.charAt(i);
            if (c >= 'a' && c <= 'z'){
                if (c == 'a' || c==  'e' || c== 'i' || c== 'o' || c== 'u'){
                    vocales++;
                } else {
                    consonantes++;
                }
            }
        }

        System.out.println("No de Vocales: " + vocales);
        System.out.println("No de Consonantes: " + consonantes);
        sc.close();
    }   
}
//