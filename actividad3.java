import java.util.Scanner;

public class actividad3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            producto p1 = new producto();
            producto p2 = new producto();

            System.out.println("Producto 1");
            capturarProducto(sc,p1);

            System.out.println("Producto 2");
            capturarProducto(sc,p1);

            p1.mostrarProducto();
            p2.mostrarProducto();

            System.out.println("Utilidad (%): ");
            double utilidad = sc.nextDouble();

            System.out.println("Producto con mayor precio: " + compararProductos(p1,p2,utilidad));

        } catch (Exception e) {
            System.out.println("Error en la captura de datos");
        }
        sc.close();
    }

    public static void capturarProducto(Scanner sc, producto p ){
        System.out.println("Descripción: ");
        p.setDescripcion(sc.nextLine());

        System.out.println("Código: ");
        p.setCodigo(sc.nextLine());

        System.out.println("Tipo: ");
        p.setTipo(sc.nextLine());

        System.out.println("Costo:");
        p.setCosto(sc.nextDouble());

        System.out.println("Impuesto: ");
        p.setImpuesto(sc.nextDouble());

        sc.nextLine();
    }

    public static String compararProductos(producto p1, producto p2, double utilidad){
        double precio1 = p1.calcularPrecio(utilidad);
        double precio2 = p2.calcularPrecio(utilidad);

        if (precio1 > precio2) 
            return p1.getDescripcion();
        else if (precio2 > precio1)
            return p2.getDescripcion();
        else 
            return "empate";
            
        }
    }
//para subir a la rama