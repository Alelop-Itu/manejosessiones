package com.alelop.aplicacionweb.manejosessiones.models;

/*
 * Autor: Alejandra López
 * Fecha: 19/11/2025
 * Descripción: Esta clase denominada Producto, sirve como **Modelo (Entidad)** para representar los datos de un
 * producto dentro del sistema. Almacena todos sus atributos, incluyendo la relación con la clase Categoria,
 * e implementa constructores y métodos Getter y Setter para la manipulación de la información.
 */

import java.time.LocalDate;

public class Producto {
    // Declaramos la variable para el ID del producto (tipo Long). Es la clave primaria de la BD.
    private Long idProducto;
    // Declaramos la variable para el nombre del producto (tipo String).
    private String nombreProducto;
    // Declaramos la variable para la categoría del producto (tipo Categoria). Esto representa la relación de composición.
    private Categoria categoria;
    // Almacena el número de unidades disponibles del producto.
    private int stock;
    // Descripción detallada del producto.
    private String descripcion;
    // Declaramos la variable para el precio de venta del producto (tipo Double).
    private Double precio;
    // Código de barras o SKU del producto.
    private String codigo;
    // Fecha de fabricación o elaboración del producto.
    private LocalDate fechaElaboracion;
    // Fecha límite de uso o consumo del producto.
    private LocalDate fechaCaducidad;
    // Indica el estado del producto (1=Activo, 0=Inactivo/Desactivado).
    private int condicion;

    // Constructor vacío de la clase Producto.
    public Producto(){
    }

    // Constructor completo de la clase Producto con todos los atributos.
    public Producto(Long idProducto, String nombreProducto, int stock, String descripcion,String tipo, Double precio, String codigo, LocalDate fechaElaboracion, LocalDate fechaCaducidad, int condicion) {
        this.idProducto = idProducto;
        this.nombreProducto = nombreProducto;
        // Crea una nueva instancia de Categoria y le asigna el nombre recibido.
        Categoria categoria = new Categoria();
        categoria.setNombre(tipo);
        this.stock = stock;
        this.descripcion = descripcion;
        this.precio = precio;
        this.codigo = codigo;
        this.fechaElaboracion = fechaElaboracion;
        this.fechaCaducidad = fechaCaducidad;
        this.condicion = condicion;
    }

    // --- MÉTODOS GETTER Y SETTER ---

    // Obtiene el ID del producto.
    public Long getIdProducto() {
        return idProducto;
    }

    // Establece el ID del producto.
    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    // Obtiene el nombre del producto.
    public String getNombreProducto() {
        return nombreProducto;
    }

    // Establece el nombre del producto.
    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    // Obtiene la Categoría asociada al producto.
    public Categoria getCategoria() {
        return categoria;
    }

    // Establece la Categoría del producto (objeto Categoria).
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    // Obtiene el stock disponible.
    public int getStock() {
        return stock;
    }

    // Establece el stock disponible.
    public void setStock(int stock) {
        this.stock = stock;
    }

    // Obtiene la descripción.
    public String getDescripcion() {
        return descripcion;
    }

    // Establece la descripción.
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    // Obtiene el precio.
    public Double getPrecio() {
        return precio;
    }

    // Establece el precio.
    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    // Obtiene el código (SKU/barras).
    public String getCodigo() {
        return codigo;
    }

    // Establece el código (SKU/barras).
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    // Obtiene la fecha de elaboración.
    public LocalDate getFechaElaboracion() {
        return fechaElaboracion;
    }

    // Establece la fecha de elaboración.
    public void setFechaElaboracion(LocalDate fechaElaboracion) {
        this.fechaElaboracion = fechaElaboracion;
    }

    // Obtiene la fecha de caducidad.
    public LocalDate getFechaCaducidad() {
        return fechaCaducidad;
    }

    // Establece la fecha de caducidad.
    public void setFechaCaducidad(LocalDate fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    // Obtiene la condición (estado) del producto.
    public int getCondicion() {
        return condicion;
    }

    // Establece la condición (estado) del producto.
    public void setCondicion(int condicion) {
        this.condicion = condicion;
    }
}