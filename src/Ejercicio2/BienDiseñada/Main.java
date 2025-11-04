package Ejercicio2.BienDiseñada;

public class Main {
    public static void main(String[] args) {

        // Creamos el producto
        Producto producto = new Producto("Camiseta", 150000);

        // Creamos la calculadora
        CalcularPrecio calculadora = new CalcularPrecio();

        // Creamos el generador de etiquetas
        GeneradorEtiquetas generador = new GeneradorEtiquetas();

        // Generamos la etiqueta
        generador.generarEtiqueta(producto, calculadora);
    }
}
