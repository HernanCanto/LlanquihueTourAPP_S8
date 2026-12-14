package model;

/**
 * Subclase de RecursoAgencia que representa a los guías turísticos.
 */
public class GuiaTuristico extends RecursoAgencia {
    private String idioma;
    private String credencialSernatur;

    public GuiaTuristico(String id, String nombre, String idioma, String credencialSernatur) {
        super(id, nombre);
        this.idioma = idioma;
        this.credencialSernatur = credencialSernatur;
    }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }

    public String getCredencialSernatur() { return credencialSernatur; }
    public void setCredencialSernatur(String credencialSernatur) { this.credencialSernatur = credencialSernatur; }

    @Override
    public String mostrarResumen() {
        return "[GUÍA TURÍSTICO] " + getNombre() + " (ID: " + getId() + ") - Idioma principal: " 
                + idioma + " | Credencial SERNATUR: " + credencialSernatur;
    }
}
