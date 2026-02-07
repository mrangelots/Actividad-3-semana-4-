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
//para subir a la rama