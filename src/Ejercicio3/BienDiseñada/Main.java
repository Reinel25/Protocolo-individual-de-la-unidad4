package Ejercicio3.BienDiseñada;

public class Main {
    public static void main(String[] args) {

        Usuario usuario = new Usuario("Reinel", "250925");

        Validador validador = new Validador();

        Autenticador autenticador = new Autenticador(validador);

        boolean autenticado = autenticador.autenticar(usuario, "250925");

        if (autenticado) {
            System.out.println("Usuario autenticado correctamente.");
        } else {
            System.out.println("Error de autenticación.");
        }
    }
}