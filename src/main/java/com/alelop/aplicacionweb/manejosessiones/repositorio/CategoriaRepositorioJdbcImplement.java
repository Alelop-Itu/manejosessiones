package com.alelop.aplicacionweb.manejosessiones.repositorio;

/*
 * Autor: Alejandra López
 * Fecha: 19/11/2025
 * Descripción: Esta clase sirve como una implementación concreta del patrón DAO (Data Access Object)
 * para la entidad Categoria. Utiliza JDBC para realizar las operaciones CRUD (Crear, Leer, Actualizar, Borrar)
 * con la tabla 'categoria' en la base de datos MySQL. Implementa la interfaz Repositorio<Categoria>.
 */

import com.alelop.aplicacionweb.manejosessiones.models.Categoria;
import com.alelop.aplicacionweb.manejosessiones.util.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaRepositorioJdbcImplement implements Repositorio<Categoria> {

    // Esta variable sirve para almacenar la conexión a la BD, necesaria para ejecutar sentencias SQL.
    private Connection connection;

    // Este constructor sirve para inyectar la conexión a la BD, la cual es manejada transaccionalmente por el Filtro.
    public CategoriaRepositorioJdbcImplement(Connection connection) {
        this.connection = connection;
    }

    // Este método sirve para obtener y devolver una lista de todas las categorías de la BD.
    @Override
    public List<Categoria> listar() throws SQLException {
        List<Categoria> categorias = new ArrayList<>();
        // Consulta SQL base para seleccionar todas las columnas de la tabla 'categoria'.
        String sql = "SELECT * FROM categoria ORDER BY id ASC";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            // Este ciclo sirve para iterar sobre los resultados y mapear cada fila a un objeto Categoria.
            while (rs.next()) {
                categorias.add(crearCategoria(rs)); // Llama a un método auxiliar para el mapeo.
            }
        }
        return categorias;
    }

    // Este método sirve para buscar y devolver una única categoría por su ID.
    @Override
    public Categoria porId(Long id) throws SQLException {
        Categoria categoria = null;
        // Consulta SQL con placeholder (?) para buscar por la clave primaria.
        String sql = "SELECT * FROM categoria WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id); // Asigna el ID al placeholder.

            try (ResultSet rs = stmt.executeQuery()) {
                // Si el resultado tiene una fila, se mapea al objeto Categoria.
                if (rs.next()) {
                    categoria = crearCategoria(rs);
                }
            }
        }
        return categoria;
    }

    // Este método sirve para insertar o actualizar una categoría en la BD.
    @Override
    public void guardar(Categoria categoria) throws SQLException {
        String sql;
        // Se define la lógica para decidir si es INSERT o UPDATE.
        // Si el ID de la categoría es null o 0, se inserta; de lo contrario, se actualiza.
        if (categoria.getId() != null && categoria.getId() > 0) {
            // Sentencia UPDATE: se usa para modificar una categoría existente.
            sql = "UPDATE categoria SET nombreCategoria = ? WHERE id = ?";
        } else {
            // Sentencia INSERT: se usa para añadir una nueva categoría.
            // NOTA: Se asume que la columna es 'nombreCategoria' en la tabla.
            sql = "INSERT INTO categoria (nombreCategoria) VALUES (?)";
        }

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, categoria.getNombre()); // Asigna el nombre de la categoría.

            if (categoria.getId() != null && categoria.getId() > 0) {
                stmt.setLong(2, categoria.getId()); // Si es UPDATE, asigna el ID para la cláusula WHERE.
            }
            stmt.executeUpdate();
        }
    }

    // Este método sirve para eliminar una categoría de forma permanente utilizando su ID.
    @Override
    public void eliminar(Long id) throws SQLException {
        // Sentencia SQL DELETE: elimina la fila donde el ID coincide.
        String sql = "DELETE FROM categoria WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id); // Asigna el ID.
            stmt.executeUpdate();
        }
    }

    // Este método sirve para desactivar una categoría (cambiar el estado a 0), asumiendo que la tabla 'categoria' tiene una columna 'condicion' (TINYINT).
    @Override
    public void desactivar(Long id) throws SQLException {
        String sql = "UPDATE categoria SET condicion = 0 WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    // Este método sirve para activar una categoría (cambiar el estado a 1).
    @Override
    public void activar(Long id) throws SQLException {
        String sql = "UPDATE categoria SET condicion = 1 WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        }
    }

    // Este método auxiliar sirve para mapear un registro de la base de datos (ResultSet) a un objeto Categoria.
    private Categoria crearCategoria(ResultSet rs) throws SQLException {
        Categoria c = new Categoria();
        c.setId(rs.getLong("id"));
        c.setNombre(rs.getString("nombreCategoria"));
        // Se asume la existencia de la columna 'condicion' en la tabla 'categoria'.
        c.setCondicion(rs.getInt("condicion"));
        return c;
    }
}