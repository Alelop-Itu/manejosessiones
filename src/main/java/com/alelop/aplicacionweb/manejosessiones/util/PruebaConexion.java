package com.alelop.aplicacionweb.manejosessiones.util;

/*Author: López Alejandra
 *Fecha: 18/11/2025
 * Descripción: Esta clase se encarga de realizar un testeo de conexión con la BD y muestra un mensaje
 * informando al usuario de si la conexión fue exitosa o no.
 *  */

import java.sql.Connection;
import java.sql.SQLException;

// Esta clase sirve para realizar una prueba funcional de la conectividad a la base de datos, usando la clase Conexion.
public class PruebaConexion {

    // Este método main sirve para ejecutar la prueba de conexión a la base de datos de forma independiente.
    public static void main(String[] args) {
        // Esta variable sirve para mantener la referencia a la conexión obtenida.
        Connection conn = null;

        // Este bloque try sirve para intentar obtener la conexión y manejar cualquier error de tipo SQL.
        try {
            // Esta línea sirve para obtener la conexión usando el método estático de la clase Conexion.
            conn = Conexion.getConnection();

            // Esta estructura de control sirve para verificar si el objeto Connection se creó exitosamente.
            if (conn != null) {
                System.out.println("Conexión exitosa a la base de datos.");
            } else {
                System.out.println("La conexión falló, pero no se lanzó una excepción.");
            }
        } catch (SQLException e) {
            // Este bloque catch sirve para capturar cualquier error de la capa de acceso a datos (por ejemplo,
            // credenciales o servidor inactivo).

            System.err.println("Error de conexión a la base de datos:");
            System.err.println("Mensaje: " + e.getMessage());
        } finally {
            // Este bloque finally sirve para garantizar que la conexión se cierre y se liberen los recursos,
            // sin importar el resultado de la prueba.
            if (conn != null) {
                try {
                    conn.close();
                    System.out.println("🔌 Conexión cerrada correctamente.");
                } catch (SQLException e) {
                    // Este catch interno sirve para manejar errores que puedan ocurrir al intentar cerrar la conexión.
                    System.err.println("Error al cerrar la conexión: " + e.getMessage());
                }
            }
        }
    }
}