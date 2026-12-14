package model;

/**
 * Subclase de RecursoAgencia que representa los vehículos de transporte turístico.
 */
public class Vehiculo extends RecursoAgencia {
    private String patente;
    private int capacidadPasajeros;

    public Vehiculo(String id, String nombre, String patente, int capacidadPasajeros) {
        super(id, nombre);
        this.patente = patente;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public String getPatente() { return patente; }
    public void setPatente(String patente) { this.patente = patente; }

    public int getCapacidadPasajeros() { return capacidadPasajeros; }
    public void setCapacidadPasajeros(int capacidadPasajeros) { this.capacidadPasajeros = capacidadPasajeros; }

    @Override
    public String mostrarResumen() {
        return "[VEHÍCULO] " + getNombre() + " (ID: " + getId() + ") - Patente: " 
                + patente + " | Capacidad: " + capacidadPasajeros + " pasajeros";
    }
}
