
package com.dev.libreriabritany;

public record TipoAutor (String nombre,String nacionalidad) {

    public TipoAutor(String nombre, String nacionalidad) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }
    
}
