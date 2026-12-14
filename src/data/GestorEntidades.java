package data;

import model.Registrable;
import model.GuiaTuristico;
import model.Vehiculo;
import model.ColaboradorExterno;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de administrar la colección genérica de objetos Registrable.
 * Aplica diseño polimórfico y diferenciación mediante el operador instanceof.
 */
public class GestorEntidades {
    private List<Registrable> listaEntidades;

    public GestorEntidades() {
        this.listaEntidades = new ArrayList<>();
    }

    public void agregarEntidad(Registrable entidad) {
        if (entidad != null) {
            listaEntidades.add(entidad);
        }
    }

    public List<Registrable> getListaEntidades() {
        return listaEntidades;
    }

    /**
     * Recorre la colección e identifica mediante instanceof el tipo específico
     * de cada entidad para generar un reporte detallado.
     */
    public String generarReporteDetallado() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== REPORTE POLIMÓRFICO DE RECURSOS (LLANQUIHUE TOUR) ===\n\n");

        int contGuias = 0;
        int contVehiculos = 0;
        int contColaboradores = 0;

        for (Registrable r : listaEntidades) {
            sb.append(r.mostrarResumen()).append("\n");

            // Aplicación explícita del operador instanceof
            if (r instanceof GuiaTuristico) {
                GuiaTuristico g = (GuiaTuristico) r;
                sb.append("   -> Lógica específica: Verificar certificación SERNATUR (").append(g.getCredencialSernatur()).append(")\n");
                contGuias++;
            } else if (r instanceof Vehiculo) {
                Vehiculo v = (Vehiculo) r;
                sb.append("   -> Lógica específica: Programar revisión técnica para patente ").append(v.getPatente()).append("\n");
                contVehiculos++;
            } else if (r instanceof ColaboradorExterno) {
                ColaboradorExterno c = (ColaboradorExterno) r;
                sb.append("   -> Lógica específica: Contrato activo con empresa ").append(c.getEmpresaProveedor()).append("\n");
                contColaboradores++;
            }
            sb.append("----------------------------------------------------------------------\n");
        }

        sb.append("\n[RESUMEN ESTADÍSTICO]\n");
        sb.append("• Total Guías Turísticos: ").append(contGuias).append("\n");
        sb.append("• Total Vehículos: ").append(contVehiculos).append("\n");
        sb.append("• Total Colaboradores Externos: ").append(contColaboradores).append("\n");
        sb.append("• Total Recursos Registrados: ").append(listaEntidades.size()).append("\n");

        return sb.toString();
    }
}
