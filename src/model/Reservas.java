package model;

import model.libros.Libro;
import model.usuarios.Usuarios;

import java.util.Queue;

public class Reservas {
   private Queue<LibroEspera> listaEspera;



    public void reservarLibro(Usuarios usuario, Libro libro){
        LibroEspera libroEspera = new LibroEspera(libro, usuario);
        listaEspera.add(libroEspera);

    }


}
