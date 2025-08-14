import java.io.Serializable;
import java.util.List;

public class Manga implements Serializable {
    private String titulo;
    private int capitulos;
    private String autor;
    private String genero;
    private double calificacion;
    private boolean enPublicacion;
    private List<String> personajesPrincipales;

    // Constructores
    public Manga() {}

    public Manga(String titulo, int capitulos, String autor, String genero, 
                 double calificacion, boolean enPublicacion, List<String> personajes) {
        this.titulo = titulo;
        this.capitulos = capitulos;
        this.autor = autor;
        this.genero = genero;
        this.calificacion = calificacion;
        this.enPublicacion = enPublicacion;
        this.personajesPrincipales = personajes;
    }

    // Getters y Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public int getCapitulos() { return capitulos; }
    public void setCapitulos(int capitulos) { 
        if (capitulos >= 0) this.capitulos = capitulos;
    }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public double getCalificacion() { return calificacion; }
    public void setCalificacion(double calificacion) { 
        if (calificacion >= 0 && calificacion <= 10) {
            this.calificacion = calificacion;
        }
    }

    public boolean isEnPublicacion() { return enPublicacion; }
    public void setEnPublicacion(boolean enPublicacion) { 
        this.enPublicacion = enPublicacion; 
    }

    public List<String> getPersonajesPrincipales() { return personajesPrincipales; }
    public void setPersonajesPrincipales(List<String> personajesPrincipales) { 
        this.personajesPrincipales = personajesPrincipales; 
    }

    // Representación textual
    @Override
    public String toString() {
        return String.format(
            "Manga: %s\n- Capítulos: %d\n- Autor: %s\n- Género: %s\n" +
            "- Calificación: ★%.1f\n- Estado: %s\n- Personajes: %s",
            titulo,
            capitulos,
            autor,
            genero,
            calificacion,
            enPublicacion ? "En publicación" : "Finalizado",
            String.join(", ", personajesPrincipales)
        );
    }
}