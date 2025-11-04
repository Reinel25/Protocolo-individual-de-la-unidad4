package Ejercicio1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Usuario usuario = new Usuario("Reinel", "250925");

        Autenticador autenticador = new Autenticador();
        Reporte reporte = new Reporte();

        Scanner sc = new Scanner(System.in);

        System.out.println("Sistema de Inicio de Sesión");
        System.out.print("Ingrese la contraseña: ");
        String contrasenaIngresada = sc.nextLine();

        boolean autenticado = autenticador.autenticador(usuario, contrasenaIngresada);

        if(autenticado) {
            System.out.println("Usuario autenticado correctamente.");
            reporte.generarReporte(usuario);
        } else {
            System.out.println("contraseña incorrecta.");
        }

        sc.close();
    }
}
