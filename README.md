# Semana 4
## Introducción
---
En esta actividad se desarrolla un programa en Java para el control de productos, aplicando los contenidos de los temas 9 al 12. Se utilizan clases con métodos avanzados y se crean objetos a partir de ellas, poniendo en práctica los principios de la programación orientada a objetos y el uso adecuado de métodos y atributos.

También se encontraran actividades que ayudaron con la practica del programa

## Código:
``` java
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

``` 
## Segunda parte del Código:
```java
public class producto {
    private String descripcion;
    private String codigo;
    private String tipo;
    private double costo;
    private double impuesto;

    public String getDescripcion(){
        return descripcion;
    }

    public String getCodifo(){
        return codigo;
    }

    public String getTipo(){
        return tipo;
    }

    public double getCosto(){
        return costo;
    }

    public double getImpuesto(){
        return impuesto;
    }

    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public void setCodigo(String codigo){
        this.codigo = codigo;
    }

    public void setTipo(String tipo){
        this.tipo = tipo;
    }

    public void setCosto(double costo){
        this.costo = costo;
    }

    public void setImpuesto(double impuesto){
        this.impuesto = impuesto;
    }

    public void mostrarProducto(){
        System.out.println("Descripción: " + descripcion); 
        System.out.println("Código; " + codigo);
        System.out.println("Tipo: " + tipo);
        System.out.println("Costo: " + costo);
        System.out.println("Impuesto: " + impuesto + "%");
    }

    public double calcularPrecio(double utilidad){
        double precioConUtilidad = costo + (costo * utilidad / 100);
        double precioFinal = precioConUtilidad + (precioConUtilidad * impuesto / 100);
        return precioFinal;
    }
} 
``` 
## Salida esperada:
![](image.png)