package com.alelop.aplicacionweb.manejosessiones.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    //Se declaran e inicializan 3 variables privada para la conexión
    private static String url = "jdbc:mysql://localhost:3306/siscompraventa?useTimezone=true&serverTimezone=UTC";
    private static String username = "root";
    private static String password = "";

    //IMPLEMENTAMOS UN MÉTODO DE TIPO CONNECTION PARA OBTENER LA CONEXION MEDIANTE LAS VARIABLES INICIADAS
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
}