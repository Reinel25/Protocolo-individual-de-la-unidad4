package Ejercicio3.MalDiseñada;

public class Usuario {

    private String nombre;
    private String contrasena;

    public Usuario(String nombre, String contrasena) {
        this.nombre = nombre;
        this.contrasena = contrasena;
    }

   // Datos
    public String getNombre() {
        return nombre;
    }

    public String getContrasena() {
        return contrasena;
    }

    // Validacion
    public boolean validarContrasena() {
        return contrasena.length() >= 6;
    }

    // Autenticacion
    public boolean autenticar(String contrasenaIngresada) {
        if (!validarContrasena()) {
            System.out.println("Contraseña inválida.");
            return false;
        }
        return contrasena.equals(contrasenaIngresada);
    }
}
