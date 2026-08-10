package com.mycompany.prueba.modelo;

public class Lugar {

    private int id;
    private String nombre;
    private String municipio;
    private String categoria;
    private String descripcion;

    // Constructor vacío
    public Lugar() {
    }

    // Constructor completo
    public Lugar(int id, String nombre, String municipio,
                 String categoria, String descripcion) {

        this.id = id;
        this.nombre = nombre;
        this.municipio = municipio;
        this.categoria = categoria;
        this.descripcion = descripcion;
    }

    // Constructor sin ID
    public Lugar(String nombre, String municipio,
                 String categoria, String descripcion) {

        this.nombre = nombre;
        this.municipio = municipio;
        this.categoria = categoria;
        this.descripcion = descripcion;
    }

    // GET ID
    public int getId() {
        return id;
    }

    // SET ID
    public void setId(int id) {
        this.id = id;
    }

    // GET NOMBRE
    public String getNombre() {
        return nombre;
    }

    // SET NOMBRE
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // GET MUNICIPIO
    public String getMunicipio() {
        return municipio;
    }

    // SET MUNICIPIO
    public void setMunicipio(String municipio) {
        this.municipio = municipio;
    }

    // GET CATEGORIA
    public String getCategoria() {
        return categoria;
    }

    // SET CATEGORIA
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    // GET DESCRIPCION
    public String getDescripcion() {
        return descripcion;
    }

    // SET DESCRIPCION
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Nombre: " + nombre
                + " | Municipio: " + municipio
                + " | Categoria: " + categoria
                + " | Descripcion: " + descripcion;
    }
}