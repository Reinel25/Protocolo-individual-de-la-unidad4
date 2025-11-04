package Ejercicio2.BienDiseñada;

public class GeneradorEtiquetas {

    public void generarEtiqueta(Producto producto, CalcularPrecio calculadora) {
        double precioFinal = calculadora.calcularPrecioConImpuesto(producto);

        System.out.println(" ETIQUETA DEL PRODUCTO ");
        System.out.println("Nombre: " + producto.getNombre());
        System.out.println("Precio final: " + precioFinal);
        System.out.println("*********************************");
    }
}