package com.dongaston.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    public static Connection getConnection() {
        Connection con = null;
        try {
            // Cargar el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Conexión a la base de datos tienda_don_gaston que creamos en Workbench
            String url = "jdbc:mysql://localhost:3306/tienda_don_gaston?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String password = "Digna123"; // Cambia esto si le pusiste contraseña a tu MySQL

            con = DriverManager.getConnection(url, user, password);
            System.out.println("¡Conexión exitosa a la Base de Datos!");
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el Driver de MySQL -> " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error de conexión -> " + e.getMessage());
        }
        return con;
    }
}