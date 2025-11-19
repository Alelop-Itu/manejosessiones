package com.alelop.aplicacionweb.manejosessiones.models;

public class Categoria {

    private Long id;
    private String nombre;
    private String descripcion;
    private int condicion;

    //Contructor vacío
    public Categoria() {
    }

    //Contructor con todos los atributos


    public Categoria(Long id, String nombre, String descripcion, int condicion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.condicion = condicion;
    }

    //Métodos Get and Set

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCondicion() {
        return condicion;
    }

    public void setCondicion(int condicion) {
        this.condicion = condicion;
    }
}