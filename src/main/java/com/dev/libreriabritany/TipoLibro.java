package com.dev.libreriabritany;



public class TipoLibro {
    
    private String nombre;
    private String nacionalidad;
    private String titulo;

    public TipoLibro(String nombre, String nacionalidad, String titulo) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.titulo = titulo;
    }
    
    public boolean mostrarDetallesLibro (String nombre, String nacionalidad, String titulo){
        return true;
    }
}
