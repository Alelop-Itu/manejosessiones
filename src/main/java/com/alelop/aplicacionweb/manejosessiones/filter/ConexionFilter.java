package com.alelop.aplicacionweb.manejosessiones.filter;
/*Author: López Alejandra
 *Fecha: 18/11/2025
 * Descripción: Esta clase se encarga de filtrar kas si¿olicitudes de petición y respuesta a un recurso.
 *  */

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletResponse;
import com.alelop.aplicacionweb.manejosessiones.util.Conexion;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;


//Implementamos una anotación. Esta anotación
//me sirve para poder utilizar la conexión en cualquier parte
@WebFilter("/*")
public class ConexionFilter implements Filter {
    /*
     * Una clase Filter en Java es un objeto que realiza tareas
     * de filtrado en las solicitudes cliente servidor
     * respuesra a un recurso: los filtros se puedes ejecu-
     * tar en servidores compatibles con Jakarta EE
     * Lso filtros interceptan solicitudes y respuestas de manera
     * dinámica para transformar o utilizar la información
     * que contienen. El filtrado se realiza mediante el
     * método doFilter*/

// Esta clase sirve como un filtro (Filter) de Jakarta EE, aplicado a todas las solicitudes ("/*"),
// para gestionar la conexión a la base de datos por cada petición.

    @Override
    // Este método sirve como el punto central del filtro: intercepta la solicitud,
    //  establece la conexión, maneja transacciones (commit/rollback) y pasa el control al siguiente recurso.

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain)
            throws IOException, ServletException {
        /*
         * request: petición que hace el cliente
         * response: respuesta del servidor
         * filterChain: Es una clase de filtro que representa el flujo de procesamiento,
         * este método llama al método chain.doFilter(request, response)
         * dentro de un filtro pasa la solicitud, el siguiente paso la clase
         * filtra o te devuelve el recurso destino que puede ser un servlet
         * o jsp
         */
        // Este bloque try-with-resources sirve para obtener la conexión y asegurar que se cierre automáticamente.
        try (Connection connection = Conexion.getConnection()) {
            // Este bloque sirve para verificar y desactivar el autocommit, permitiendo el control
            // manual de las transacciones.
            if (connection.getAutoCommit()) {
                //se cambia a conexión no automática
                connection.setAutoCommit(false);
            }
            try {
                // Esta línea sirve para agregar la conexión al objeto request, permitiendo que
                // servlets o DAOs accedan a ella durante el procesamiento.
                request.setAttribute("conn", connection);

                // Este método sirve para pasar la solicitud y la respuesta al siguiente filtro o al recurso de destino (servlet/JSP).
                filterChain.doFilter(request, response);

                /*
                 * Si el procesamineto se realizo corectamente sin lanzar excepciones, se confirma
                 * la solicitud, y se aplica todos los cambios a la base de datos*/
                // Esta línea sirve para confirmar la transacción y hacer permanentes los cambios
                // si no hubo errores.
                connection.commit(); //respuesta SQL

                /*
                 * Si courre algun error durante el procesamiento (dentro del doFilter), se
                 * captura la excepción */
            } catch (SQLException e) {
                // Este bloque sirve para capturar cualquier excepción SQL que ocurra durante la transacción.

                // Esta línea sirve para deshacer todos los cambios realizados desde
                // el inicio de la transacción (rollback), manteniendo la integridad de los datos.
                connection.rollback();

                // Código comentado para enviar un error 500 al cliente.
                /*((HttpServletResponse)
                response).sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                e.getMessage());
                e.printStackTrace();*/
            }

            // Este bloque catch sirve para capturar cualquier excepción SQL de la conexión (como fallos al abrirla o al hacer rollback/commit) y relanzarla como una RuntimeException.
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}