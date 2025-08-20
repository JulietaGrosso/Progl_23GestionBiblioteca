package model;

import Exceptions.LibroExistenteException;
import Exceptions.LibroNoDisponibleException;
import Exceptions.UsuarioExistente;
import model.categorias.Categoria;
import model.libros.Libro;
import model.usuarios.Usuarios;

import java.util.*;

public class Biblioteca {
    private String nombre;
    private Set<Libro> catalogo;
    private Set<Usuarios> usuariosActivos;
    private List<Prestamo> historial;

    public Biblioteca() {
        this.catalogo = new HashSet<>();
        this.usuariosActivos = new HashSet<>();
        this.historial = new ArrayList<>();
    }

    public void agregarLibros(Libro libro) throws LibroExistenteException {
        Libro libroExistente = buscarLibro(libro.getIsbn());

        if (libroExistente == null){
            this.catalogo.add(libro);
            System.out.println("Se agregó el libro " + libro.getTitulo());
        } else {
            throw new LibroExistenteException("El ISBN del libro ya se encuentra registrado");
        }
    }

    public Libro buscarLibro(int isbn) {
        for(Libro libro : this.catalogo){
            if (libro.getIsbn() == isbn){
                return libro;
            }
        }
        return null;
    }

    public Libro buscarLibroDisponible(int isbn) throws LibroNoDisponibleException {
        Libro libro = this.buscarLibro(isbn);
        if(libro != null && libro.isEstado())
            return libro;
        throw new LibroNoDisponibleException("Libro No Disponible");
    }


    public void agregarUsuario(Usuarios usuario) throws UsuarioExistente {

        for (Usuarios usuarioActivo : usuariosActivos) {
            if(usuarioActivo.getIdUsuario() == usuario.getIdUsuario()){
                throw new UsuarioExistente("El Usuario ya existe");
            }
        }
        this.usuariosActivos.add(usuario);
        System.out.println("Se agregó el usuario " + usuario.getNombreUsuario());

    }



    public void prestarLibro(Usuarios usuario, Libro libro, Date fechaPrestamo, Date fechaDevolucion){
        Prestamo prestamo = new Prestamo(libro,usuario,fechaPrestamo,fechaDevolucion);
        historial.add(prestamo);
    }

    public void mostrarHistorial(Usuarios usuario){
        System.out.println("Los libros retirados por el Usuario " + usuario.getNombreUsuario() + " Son:");
        for(Prestamo prestamo : this.historial ){
            if( prestamo.getUsuario().getIdUsuario() == usuario.getIdUsuario()){
                System.out.println("Libro: " + prestamo.getLibro().getTitulo() + " .fecha de prestamo " + prestamo.getFechaPrestamo()
                + " fecha de devolución: " + prestamo.getFechaDevolucion());
            }
        }
    }


    public List<Libro> obtenerLibrosCategoria(Categoria categoria){
        List<Libro> librosCategoria = new ArrayList<>();

        for(Libro libro : catalogo){
            if(libro.getCategoria().getNombre().equals(categoria.getNombre())){
                librosCategoria.add(libro);
            }
        }
        return librosCategoria;
    }





}
