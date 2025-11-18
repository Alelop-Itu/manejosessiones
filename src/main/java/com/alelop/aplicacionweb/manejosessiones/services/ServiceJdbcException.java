package com.alelop.aplicacionweb.manejosessiones.services;

/*Author: López Alejandra
 *Fecha: 18/11/2025
 * Descripción: Esta clase se encarga de presentar las excepciones que se puedan dar al usar la BD
 *  */
public class ServiceJdbcException extends RuntimeException {
    /*Implementamos un constructor donde recibe como parametro un mensaje
    Luego llamamos a la clase constructor de la clase padre para que
    lance la expeción
    */

    public ServiceJdbcException(String message) {
        super(message);
    }

    /*Implementamos un constructor donde recibe dos parámetros de tipo String como el mensaje
     *y la causa de la excepcion
     * Luego se invoca al constructor de la clase padre donde devuelve la causa de forma técnica*/
    public ServiceJdbcException(String message, Throwable cause) {
        super(message,cause);
    }
}