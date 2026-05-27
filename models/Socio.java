package models;

import java.util.ArrayList;
import records.SocioInfo;

public class Socio {

    private static int contadorId = 1;
    private int id;
    private String nombre;
    private String email;
    private ArrayList<Libro> librosRentados;

    public Socio(SocioInfo socioInfo) {
        this.id = contadorId++;
        this.nombre = socioInfo.nombre();
        this.email = socioInfo.email();
        this.librosRentados = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public ArrayList<Libro> getLibrosRentados() {
        return librosRentados;
    }

    public void agregarLibro(Libro libro) {
        librosRentados.add(libro);
    }

    public void quitarLibro(Libro libro) {
        librosRentados.remove(libro);
    }

    public String toString() {
        return String.format("[%d] %s | %s | Libros asignados: %d", 
            id, nombre, email, librosRentados.size()
        );
    }
}
