package Ejercicio3.MalDiseñada;

public class Main {
    public static void main(String[] args) {

        // Creamos un usuario
        Usuario usuario = new Usuario("Reinel", "250925");

        // Intentamos autenticar con la contraseña correcta
        boolean autenticado = usuario.autenticar("250925");

        if (autenticado) {
            System.out.println("Usuario autenticado correctamente.");
        } else {
            System.out.println("Error de autenticación.");
        }
    }
}