package Ejercicio1;

public class Autenticador {

    public boolean autenticador(Usuario usuario, String contrasenaIngresada) {
        return usuario.getContrasena().equals(contrasenaIngresada);
    }
}

