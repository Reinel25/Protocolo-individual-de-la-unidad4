package Ejercicio2.BienDiseñada;

public class CalcularPrecio {

    public double calcularPrecioConImpuesto(Producto producto) {
        return producto.getPrecioBase() * 1.19;
    }
}