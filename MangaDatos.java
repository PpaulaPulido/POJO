import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MangaDatos {
    private final Scanner scanner;

    public MangaDatos() {
        this.scanner = new Scanner(System.in);
    }

    public Manga crearMangaDesdeConsola() {
        System.out.println("\n--- INGRESO DE NUEVO MANGA ---");
        
        String titulo = leerString("Título del manga: ");
        int capitulos = leerEntero("Número de capítulos: ", 0);
        String autor = leerString("Autor: ");
        String genero = leerString("Género: ");
        double calificacion = leerDouble("Calificación (0-10): ", 0, 10);
        boolean enPublicacion = leerBooleano("¿Está en publicación? (s/n): ");
        List<String> personajes = leerPersonajes();
        
        return new Manga(titulo, capitulos, autor, genero, 
                        calificacion, enPublicacion, personajes);
    }

    private String leerString(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    private int leerEntero(String mensaje, int minimo) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = Integer.parseInt(scanner.nextLine());
                if (valor >= minimo) return valor;
                System.out.printf("Error: Debe ser mayor o igual a %d\n", minimo);
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido");
            }
        }
    }

    private double leerDouble(String mensaje, double minimo, double maximo) {
        while (true) {
            try {
                System.out.print(mensaje);
                double valor = Double.parseDouble(scanner.nextLine());
                if (valor >= minimo && valor <= maximo) return valor;
                System.out.printf("Error: Debe estar entre %.1f y %.1f\n", minimo, maximo);
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido");
            }
        }
    }

    private boolean leerBooleano(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String respuesta = scanner.nextLine().trim().toLowerCase();
            if (respuesta.equals("s")) return true;
            if (respuesta.equals("n")) return false;
            System.out.println("Error: Responda 's' para sí o 'n' para no");
        }
    }

    private List<String> leerPersonajes() {
        List<String> personajes = new ArrayList<>();
        System.out.println("Ingrese personajes principales (escriba 'fin' para terminar):");
        
        while (true) {
            System.out.print("Personaje #" + (personajes.size() + 1) + ": ");
            String personaje = scanner.nextLine().trim();
            
            if (personaje.equalsIgnoreCase("fin")) {
                if (personajes.isEmpty()) {
                    System.out.println("Debe ingresar al menos un personaje");
                    continue;
                }
                break;
            }
            
            if (!personaje.isEmpty()) {
                personajes.add(personaje);
            }
        }
        return personajes;
    }
}