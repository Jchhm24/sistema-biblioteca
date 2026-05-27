package models;

import interfaces.IPrestable;
import records.LibroInfo;

public class Libro implements IPrestable {

    private static int contadorId = 1;
    private int id;
    private String titulo;
    private String autor;
    private int anio;
    private boolean disponible;
    private Socio socioActual;

    public Libro(LibroInfo libroInfo) {
        this.id = contadorId++;
        this.titulo = libroInfo.titulo();
        this.autor = libroInfo.autor();
        this.anio = libroInfo.anio();
        this.disponible = true;
        this.socioActual = null;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    // ESTAS FUNCIONES SON OBLIGATORIAS YA QUE PROVIENE DEL INTERFACE IPrestable

    @Override
    public void rentar(Socio socio) {
        this.disponible = false;
        this.socioActual = socio;

        socio.agregarLibro(this); // CON EL THIS HACEMOS REFERENCIA AL MISMO OBJETO (LIBRO)
    }

    @Override
    public void devolver() {
        disponible = true;
        socioActual.quitarLibro(this);
        socioActual = null;
    }

    public String toString() {
        // NOTE: %d => entero, %s => string, HAY MAS FORMATOS PARA OTRAS VARIABLES
        return String.format(
            "[%d] %s | (%d) | %s",
            id,
            titulo,
            anio,
            disponible ? "Disponible" : "Rentado por:" + socioActual.getNombre()
        );
    }
}
