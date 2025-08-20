package model;

import model.libros.Libro;
import model.usuarios.Usuarios;

public class LibroEspera {
    private Libro libro;
    private Usuarios usuario;

    public LibroEspera(Libro libro, Usuarios usuario) {
        this.libro = libro;
        this.usuario = usuario;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public Usuarios getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuarios usuario) {
        this.usuario = usuario;
    }



}
