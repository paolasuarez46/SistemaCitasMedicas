package com.mycompany.sistemacitasmedicas;

public class SistemaCitasMedicas {

    public static void main(String[] args) {
        // Instanciamos la clase conexión
        Conexion objetoConexion = new Conexion();
        
        // Llamamos al método que conecta y muestra los 6 pacientes
        objetoConexion.mostrarPacientes();
        
        System.out.println("Ejecución finalizada.");
    }
}