package model;

/**
 * Clase base abstracta para los recursos de la agencia Llanquihue Tour.
 * Implementa la interfaz Registrable para establecer el comportamiento común.
 */
public abstract class RecursoAgencia implements Registrable {
    protected String id;
    protected String nombre;

    public RecursoAgencia(String id, String nombre) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID no puede estar vacío.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.id = id;
        this.nombre = nombre;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre;
    }
}
