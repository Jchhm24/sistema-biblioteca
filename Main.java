import java.util.ArrayList;
import java.util.Scanner;

import models.Libro;
import models.LibroDigital;
import models.Socio;
import records.LibroInfo;
import records.SocioInfo;

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Libro> libros = new ArrayList<>();
    static ArrayList<Socio> socios = new ArrayList<>();
    
    public static void main(String[] args) {
        int opcion = 0;

        do {
            limpiarConsola();
            System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1. Agregar libro físico");
            System.out.println("2. Agregar libro digital");
            System.out.println("3. Registrar socio");
            System.out.println("4. Listar libros");
            System.out.println("5. Listar socios");
            System.out.println("6. Rentar libro a socio");
            System.out.println("7. Devolver libro");
            System.out.println("8. Buscar libro por título");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> agregarLibro();
                case 2 -> agregarLibroDigital();
                case 3 -> registrarSocio();
                case 4 -> listarLibros();
                case 5 -> listarSocios();
                case 6 -> rentarLibro();
                case 7 -> devolverLibro();
                case 8 -> buscarLibro();
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    static void agregarLibro() {

        limpiarConsola();
        System.out.println("\n===== AGREGAR LIBRO =====");
        System.out.print("Titulo: ");
        String titulo = scanner.nextLine();
        
        System.out.print("Autor: ");
        String autor = scanner.nextLine();

        System.out.print("Año del libro: ");
        int anio = scanner.nextInt();
        scanner.nextLine();

        LibroInfo libroInfo = new LibroInfo(titulo, autor, anio);
        libros.add(new Libro(libroInfo));

        System.out.println("\nLibro agregado exitosamente.Haga clic en Enter para continuar...");
        scanner.nextLine();
    }

    static void agregarLibroDigital() {
        limpiarConsola();
        System.out.println("\n===== AGREGAR LIBRO DIGITAL =====");
        System.out.print("Titulo: ");
        String titulo = scanner.nextLine();
        
        System.out.print("Autor: ");
        String autor = scanner.nextLine();

        System.out.print("Año del libro: ");
        int anio = scanner.nextInt();

        System.out.print("Tamaño MB: ");
        float tamanioMB = scanner.nextFloat();
        scanner.nextLine();

        LibroInfo libroInfo = new LibroInfo(titulo, autor, anio);
        libros.add(new LibroDigital(libroInfo, tamanioMB));

        System.out.println("\nLibro digital agregado exitosamente.Haga clic en Enter para continuar...");
        scanner.nextLine();
    }

    static void registrarSocio() {
        limpiarConsola();
        System.out.println("\n===== AGREGAR SOCIO =====");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();

        SocioInfo socioInfo = new SocioInfo(nombre, email);
        socios.add(new Socio(socioInfo));

        System.out.println("\nSocio agregado exitosamente.Haga clic en Enter para continuar...");
        scanner.nextLine();
    }

    static void listarLibros() {
        limpiarConsola();
        System.out.println("\n===== LIBROS REGISTRADOS =====");

        if(libros.isEmpty()) {
            System.out.println("No hay libros registrados. Clic en Enter para continuar...");
            scanner.nextLine();
        } else {
            libros.forEach(System.out::println);
            System.out.println("\nHaga clic en Enter para continuar...");
            scanner.nextLine();
        }
    }

    static void listarSocios() {
        limpiarConsola();
        System.out.println("\n===== SOCIOS REGISTRADOS =====");

        if (socios.isEmpty()) {
            System.out.println("No hay socio registrados. Clic en Enter para continuar...");
            scanner.nextLine();
        } else {
            socios.forEach(System.out::println);
            System.out.println("\nHaga clic en Enter para continuar...");
            scanner.nextLine();
        }
        
    }

    static void rentarLibro() {
        limpiarConsola();
        System.out.println("\n===== RENTAR LIBRO =====");

        if(libros.isEmpty() || libros.stream().noneMatch(Libro::isDisponible)) {
            System.out.println("No hay libros disponibles para rentar. Clic en Enter para continuar...");
            scanner.nextLine();
        } else {
            System.out.println("Libros disponibles:");
            libros.stream().filter(libro -> libro.isDisponible()).forEach(System.out::println);
    
            System.out.print("\nIngrese el ID del libro a rentar: ");
            int libroId = scanner.nextInt();
    
            System.out.println("Socios disponibles:");
            socios.forEach(System.out::println);
    
            System.out.print("\nIngrese el ID del socio: ");
            int socioId = scanner.nextInt();
    
            scanner.nextLine();
    
            Libro libro = libros.stream().filter(lib -> lib.getId() == libroId).findFirst().orElse(null);
            Socio socio = socios.stream().filter(s -> s.getId() == socioId).findFirst().orElse(null);
    
            if(libro != null && socio != null) {
                libro.rentar(socio);
                System.out.println("\nLibro rentado exitosamente. Haga clic en Enter para continuar...");
                scanner.nextLine();
            } else {
                System.out.println("Libro o socio no encontrado. Clic en Enter para continuar...");
                scanner.nextLine();
            }
        }
    }

    static void devolverLibro() {
        limpiarConsola();
        System.out.println("\n===== DEVOLVER LIBRO =====");

        if(libros.isEmpty() || libros.stream().allMatch(Libro::isDisponible)) {
            System.out.println("No hay libros rentados. Clic para continuar...");
            scanner.nextLine();
        } else {
            System.out.println("Libros rentados:");
            libros.stream().filter(libro -> !libro.isDisponible()).forEach(System.out::println);

            System.out.print("\nIngrese el ID del libro a devolver: ");
            int libroId = scanner.nextInt();

            Libro libro = libros.stream().filter(lib -> lib.getId() == libroId).findFirst().orElse(null);

            if(libro != null) {
                libro.devolver();
                System.out.println("\nLibro devuelto exitosamente. Haga clic en Enter para continuar...");
                scanner.nextLine();
            } else {
                System.out.println("Libro no encontrado o no está rentado. Clic en Enter para continuar...");
                scanner.nextLine();
            }
        }
    }

    static void buscarLibro() {
        limpiarConsola();
        System.out.println("\n===== BUSCAR LIBRO POR TÍTULO =====");
        System.out.print("Escribe el titulo del libro: ");
        String titulo = scanner.nextLine();

        System.out.println("Libros encontrados: ");
        libros.stream()
            .filter(libro -> libro.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
            .forEach(System.out::println);

        System.out.println("\nHaga clic en Enter para continuar...");
        scanner.nextLine();
        
    }

    static void limpiarConsola() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
