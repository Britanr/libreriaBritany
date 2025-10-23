
package com.dev.libreriabritany;

import java.util.ArrayList;


public class Biblioteca {
    
    private TipoAutor[] Autores = new TipoAutor[5];
    private ArrayList<TipoLibro> libro;

    public Biblioteca(ArrayList<TipoLibro> libro) {
        this.libro = libro;
    }
    //metodos
    
    public boolean agregarLibro (){
        return true;
    }
    
    public ArrayList<TipoLibro> mostrarLibros (){
        return null;
    }
}