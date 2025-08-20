package model.libros;

import model.categorias.Categoria;

public class AudioLibro extends Libro{
    public AudioLibro(int isbn, String titulo, String autor, Categoria categoria, boolean estado) {
        super(isbn, titulo, autor, categoria, estado);
    }

    public void escucharLibro(){
        System.out.println("Escuchando libro: " + this.getTitulo());
    }
}
