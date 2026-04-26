package com.mycompany.sistemacitasmedicas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Conexion {

    Connection conectar = null;

    // Configuración basada en tu phpMyAdmin
    String usuario = "root";
    String password = "";
    String bd = "citas_medicas_sugar"; 
    String ip = "localhost";
    String puerto = "3307"; // Usamos 3307 según tu servidor

    String cadena = "jdbc:mysql://" + ip + ":" + puerto + "/" + bd;

    public Connection establecerConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conectar = DriverManager.getConnection(cadena, usuario, password);
            System.out.println("¡CONEXIÓN EXITOSA A LA BASE DE DATOS!");
        } catch (Exception e) {
            System.out.println("No se pudo conectar a la base de datos, error: " + e.toString());
        }
        return conectar;
    }

    public void mostrarPacientes() {
        String sql = "SELECT * FROM pacientes"; 
        try {
            Statement st = establecerConexion().createStatement();
            ResultSet rs = st.executeQuery(sql);
            
            System.out.println("\n--- LISTA DE PACIENTES REGISTRADOS ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + 
                                   " | Nombre: " + rs.getString("nombre") + 
                                   " | Cédula: " + rs.getString("cedula") +
                                   " | Correo: " + rs.getString("correo"));
            }
            System.out.println("--------------------------------------\n");
        } catch (Exception e) {
            System.out.println("Error al consultar los datos: " + e.toString());
        }
    }
}