package model.usuarios;

import model.Prestamo;

import java.util.List;

public class Usuarios {
    private int idUsuario;
    private String nombreUsuario;
    private List<Prestamo> historialPrestamos;

    public Usuarios(int idUsuario,String nombreUsuario){
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public void mostrarHistorialPrestamo(){

    }

}
