package Ejercicio3.BienDiseñada;

public class Autenticador {

    private Validador validador;

    public Autenticador(Validador validador) {
        this.validador = validador;
    }

    public boolean autenticar(Usuario usuario, String contrasenaIngresada) {
        if (!validador.validarContrasena(usuario.getContrasena())) {
            System.out.println("Contraseña inválida.");
            return false;
        }
        return usuario.getContrasena().equals(contrasenaIngresada);
    }
}
