package com.alelop.aplicacionweb.manejosessiones.repositorio;
/*
 * Autor: Alejandra López
 * Fecha: 19/11/2025
 * Descripción: Esta clase denominada Producto, sirve como **Modelo (Entidad)** para representar los datos de un
 * producto dentro del sistema. Almacena todos sus atributos, incluyendo la relación con la clase Categoria,
 * e implementa constructores y métodos Getter y Setter para la manipulación de la información.
 */

import java.util.List;
import java.sql.SQLException;

/*
 * Descripción: Esta interfaz sirve para definir el contrato (métodos) que deben implementar
 * todas las clases DAO (Data Access Object) del proyecto.
 * Utiliza genéricos <T> para permitir su uso con diferentes entidades (Producto, Cliente, etc.).
 * @param <T> El tipo de objeto de la entidad (e.g., Producto) que manejará el repositorio.
 */

public interface Repositorio<T> {

    // Este método sirve para obtener y devolver una lista de todos los objetos de la entidad T en la base de datos.
    List<T> listar() throws SQLException;

    // Este método sirve para buscar y devolver un único objeto de la entidad T utilizando su ID como parámetro.
    T porId(Long id) throws SQLException;

    // Este método sirve para persistir la información: se utiliza tanto para insertar un nuevo registro como para actualizar uno existente.
    void guardar(T t) throws SQLException;

    // Este método sirve para eliminar permanentemente un registro de la base de datos utilizando su ID.
    void eliminar(Long id) throws SQLException;

    // Este método sirve para cambiar el estado de un registro a inactivo (condicion = 0) sin borrarlo físicamente (Soft Delete).
    void desactivar(Long id) throws SQLException;

    // Este método sirve para cambiar el estado de un registro a activo (condicion = 1).
    void activar(Long id) throws SQLException;
}