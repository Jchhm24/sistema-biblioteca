package models;

import records.LibroInfo;

public class LibroDigital extends Libro {

    private double tamanioMB;

    public LibroDigital(LibroInfo libroInfo, double tamanioMB) {
        super(libroInfo);
        this.tamanioMB = tamanioMB;
    }

    public double getTamanioMB() {
        return tamanioMB;
    }

    @Override
    public String toString() {
        return String.format(
            "%s | Tamaño: %.2f MB",
            super.toString(),
            tamanioMB
        );
    }
}
