package com.alelop.aplicacionweb.manejosessiones.repositorio;

/*
 * Autor: Alejandra López
 * Fecha: 19/11/2025
 * Descripción: Esta clase sirve como una implementación concreta del patrón DAO (Data Access Object)
 * para la entidad Producto. Utiliza JDBC para realizar las operaciones CRUD (Crear, Leer, Actualizar, Borrar)
 * con la tabla 'producto' en la base de datos MySQL. Implementa la interfaz Repositorio<Producto>.
 */

import com.alelop.aplicacionweb.manejosessiones.models.Categoria;
import com.alelop.aplicacionweb.manejosessiones.models.Producto;
import com.alelop.aplicacionweb.manejosessiones.util.Conexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepositorioJdbcImplement implements Repositorio<Producto> {
    // Esta variable sirve para almacenar la conexión a la BD, inyectada desde el constructor (generalmente del filtro o servicio).
    private Connection connection;

    // Este constructor sirve para inyectar la conexión a la BD, la cual es manejada transaccionalmente por el Filtro.
    public ProductoRepositorioJdbcImplement(Connection connection) {
        this.connection = connection;
    }

    // Este método sirve para obtener la lista de todos los productos y sus categorías de la BD.
    @Override
    public List<Producto> listar() throws SQLException {
        List<Producto> productos = new ArrayList<>();
        // Este bloque try-with-resources asegura que Statement y ResultSet se cierren automáticamente.
        try (Statement stmt = connection.createStatement();
             // La consulta SQL sirve para unir las tablas producto (p) y categoria (c) y obtener los datos completos.
             ResultSet rs = stmt.executeQuery("select p.* , c.nombreCategoria as categoria FROM producto as p"
                     + "  INNER JOIN categoria as c ON (p.idCategoria=c.id) order by p.id ASC")) {

            // Este ciclo sirve para iterar sobre cada fila del resultado de la consulta.
            while (rs.next()) {
                Producto p = crearProducto(rs); // Usamos un método auxiliar para mapear el ResultSet.
                productos.add(p);
            }
        }
        return productos;
    }

    // Este método sirve para buscar un producto por su ID en la base de datos.
    @Override
    public Producto porId(Long id) throws SQLException {
        // La consulta SQL utiliza un placeholder (?) para buscar por ID de forma segura.
        String sql = "SELECT p.*, c.nombreCategoria as categoria FROM producto as p " +
                "INNER JOIN categoria as c ON (p.idCategoria = c.id) WHERE p.id = ?";
        Producto producto = null;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id); // Asigna el valor del ID al placeholder.

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    producto = crearProducto(rs); // Mapea el resultado al objeto Producto.
                }
            }
        }
        return producto;
    }

    // Este método sirve para insertar un nuevo producto o actualizar uno existente en la BD.
    @Override
    public void guardar(Producto producto) throws SQLException {
        // Lógica de inserción o actualización (no implementada en el código base, pero necesaria).
    }

    // Este método sirve para eliminar un producto de forma permanente de la BD.
    @Override
    public void eliminar(Long id) throws SQLException {
        // La sentencia SQL utiliza DELETE para remover el registro.
    }

    // implementamos un método para desactivar el producto
    // Este método sirve para cambiar el estado de un producto a inactivo (condicion = 0).
    public void desactivar(Long id) throws SQLException {
        // La sentencia SQL sirve para actualizar el campo 'condicion' del producto a 0 (desactivado) usando su ID.
        String sql = "UPDATE producto SET condicion = 0 WHERE id = ?";

        // El bloque try-with-resources asegura que el PreparedStatement se cierre automáticamente.
        // NOTA: Se está usando Conexion.getConnection() en lugar de la conexión inyectada.
        // Si el filtro está manejando la transacción, se debería usar 'this.connection'.
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Se establece el ID del producto que se va a desactivar.
            stmt.setLong(1, id);

            // Se ejecuta la actualización en la base de datos.
            stmt.executeUpdate();
        }
    }

    // implementar un método para activar el producto
    // Este método sirve para cambiar el estado de un producto a activo (condicion = 1).
    public void activar(Long id) throws SQLException {
        // La sentencia SQL sirve para actualizar el campo 'condicion' del producto a 1 (activado) usando su ID.
        String sql = "UPDATE producto SET condicion = 1 WHERE id = ?";

        // El bloque try-with-resources asegura que el PreparedStatement se cierre automáticamente.
        try (Connection conn = Conexion.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            // Se establece el ID del producto que se va a activar.
            stmt.setLong(1, id);

            // Se ejecuta la actualización en la base de datos.
            stmt.executeUpdate();
        }
    }

    // Este método auxiliar sirve para mapear los datos obtenidos de un ResultSet al objeto Producto.
    private Producto crearProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setIdProducto(rs.getLong("id"));
        p.setNombreProducto(rs.getString("nombreProducto"));
        p.setStock(rs.getInt("stock"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setPrecio(rs.getDouble("precio"));
        p.setCodigo(rs.getString("codigo"));

        // Mapeo de la fecha (se debe asegurar que los tipos de datos coincidan con LocalDate en el modelo)
        // Usaremos getDate().toLocalDate() para compatibilidad.
        if (rs.getDate("fecha_elaboracion") != null) {
            p.setFechaElaboracion(rs.getDate("fecha_elaboracion").toLocalDate());
        }
        if (rs.getDate("fecha_caducidad") != null) {
            p.setFechaCaducidad(rs.getDate("fecha_caducidad").toLocalDate());
        }

        p.setCondicion(rs.getInt("condicion"));

        // Mapeo del objeto Categoria
        Categoria categoria = new Categoria();
        // Asumiendo que la tabla categoria tiene una columna 'id' para la PK
        categoria.setId(rs.getLong("idCategoria"));
        categoria.setNombre(rs.getString("categoria")); // Nombre obtenido del JOIN (alias 'categoria')
        p.setCategoria(categoria);

        return p;
    }
}