import Exceptions.LibroExistenteException;
import Exceptions.LibroNoDisponibleException;
import Exceptions.UsuarioExistente;
import model.Biblioteca;
import model.categorias.Categoria;
import model.libros.Libro;
import model.usuarios.Usuarios;

import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws LibroExistenteException, UsuarioExistente, LibroNoDisponibleException {

        Biblioteca biblioteca = new Biblioteca();

        Categoria programacion = new Categoria("Programación");
        Categoria literatura = new Categoria("Literatura");
        Categoria matematica = new Categoria("matemática");
        Categoria historia = new Categoria("Historia");

// Libros
        Libro poo = new Libro(978897543, "POO para principiantes", "Juan", programacion, true);
        Libro alg = new Libro(978123456, "Algoritmos y estructuras de datos", "María", programacion, true);
        Libro novela = new Libro(978654321, "La Odisea", "Homero", literatura, true);
        Libro novela2 = new Libro(978654321, "Al Faro", "Virginia Wolf", literatura, true);
        Libro fisica = new Libro(978987111, "Introducción a la Física Cuántica", "Einstein", matematica, true);
        Libro revHistoria = new Libro(978222333, "Historia Universal", "Ibañez", historia, true);

// Usuarios
        Usuarios usuario1 = new Usuarios(1, "Donato");
        Usuarios usuario2 = new Usuarios(2, "Leia");
        Usuarios usuario3 = new Usuarios(3, "Johnny");
        Usuarios usuario4 = new Usuarios(4, "Mateo");
        Usuarios usuario5 = new Usuarios(5, "María");


        biblioteca.agregarLibros(poo);
        biblioteca.agregarLibros(alg);
        biblioteca.agregarLibros(novela);
        biblioteca.agregarLibros(fisica);

        try {
            biblioteca.agregarLibros(fisica);
        } catch (LibroExistenteException e) {
            e.printStackTrace();
        }

        biblioteca.agregarLibros(revHistoria);

        biblioteca.agregarUsuario(usuario1);
        biblioteca.agregarUsuario(usuario2);
        biblioteca.agregarUsuario(usuario3);
        biblioteca.agregarUsuario(usuario4);
        try {
            biblioteca.agregarUsuario(usuario4);
        } catch (UsuarioExistente e) {
            e.printStackTrace();
        }
        biblioteca.agregarUsuario(usuario5);

        System.out.println("Se encontró el libro : " + biblioteca.buscarLibroDisponible(978897543).getTitulo());
        try {
            biblioteca.buscarLibroDisponible(978898);
        } catch (LibroNoDisponibleException e) {
            e.printStackTrace();
        }

        biblioteca.prestarLibro(usuario1, novela,
                new Date(2025-1900, 6, 23),   // 23/07/25
                new Date(2025-1900, 7, 18));  // 18/08/25

        biblioteca.prestarLibro(usuario2, poo,
                new Date(2025-1900, 5, 20),   // 20/06/25
                new Date(2025-1900, 6, 2));   // 02/07/25

        biblioteca.prestarLibro(usuario1, novela2,
                new Date(2025-1900, 6, 9),    // 09/07/25
                new Date(2025-1900, 7, 13));

        biblioteca.mostrarHistorial(usuario1);

        biblioteca.obtenerLibrosCategoria(literatura);








    }
}