package model;

/**
 * Interfaz que define el contrato de comportamiento común
 * para todas las entidades registrables de Llanquihue Tour.
 */
public interface Registrable {
    /**
     * Devuelve una cadena de texto con el resumen formateado de la entidad.
     * @return Resumen ejecutivo de la entidad.
     */
    String mostrarResumen();
}
