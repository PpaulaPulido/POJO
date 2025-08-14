import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        MangaDatos inputService = new MangaDatos();
        List<Manga> biblioteca = new ArrayList<>();
        
        System.out.println("==== SISTEMA DE GESTIÓN DE MANGAS ====");
        
        // Ingresar varios mangas
        while (true) {
            biblioteca.add(inputService.crearMangaDesdeConsola());
            
            System.out.print("\n¿Desea ingresar otro manga? (s/n): ");
            if (!new java.util.Scanner(System.in).nextLine().equalsIgnoreCase("s")) {
                break;
            }
        }
        
        // Mostrar resultados
        System.out.println("\n\n=== BIBLIOTECA DE MANGAS ===");
        for (Manga manga : biblioteca) {
            System.out.println("\n" + manga);
            System.out.println("-----------------------------");
        }
        
        // Estadísticas
        System.out.printf("\nTotal de mangas registrados: %d", biblioteca.size());
    }
}