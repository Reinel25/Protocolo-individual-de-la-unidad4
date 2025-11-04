package Ejercicio2.MalDiseñada;

public class Producto {

    private String nombre;
    private double precioBase;

    public Producto(String nombre, double precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    // Responsabilidad diferente
    public double calcularPrecioConImpuesto() {
        return precioBase * 1.19; // 19% de IVA
    }

    // otra responsabilidad diferente

    public void generarEtiqueta() {
        System.out.println(" ETIQUETA DEL PRODUCTO ");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio final: " + calcularPrecioConImpuesto());
    }
}
