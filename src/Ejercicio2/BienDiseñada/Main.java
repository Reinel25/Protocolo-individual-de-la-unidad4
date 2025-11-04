package Ejercicio2.BienDiseñada;

public class Main {
    public static void main(String[] args) {

        Producto producto = new Producto("Camiseta", 150000);

        CalcularPrecio calculadora = new CalcularPrecio();

        GeneradorEtiquetas generador = new GeneradorEtiquetas();

        generador.generarEtiqueta(producto, calculadora);
    }
}
