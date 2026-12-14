package model;

/**
 * Subclase de RecursoAgencia que representa proveedores y colaboradores externos.
 */
public class ColaboradorExterno extends RecursoAgencia {
    private String empresaProveedor;
    private String servicioPrestado;

    public ColaboradorExterno(String id, String nombre, String empresaProveedor, String servicioPrestado) {
        super(id, nombre);
        this.empresaProveedor = empresaProveedor;
        this.servicioPrestado = servicioPrestado;
    }

    public String getEmpresaProveedor() { return empresaProveedor; }
    public void setEmpresaProveedor(String empresaProveedor) { this.empresaProveedor = empresaProveedor; }

    public String getServicioPrestado() { return servicioPrestado; }
    public void setServicioPrestado(String servicioPrestado) { this.servicioPrestado = servicioPrestado; }

    @Override
    public String mostrarResumen() {
        return "[COLABORADOR EXTERNO] " + getNombre() + " (ID: " + getId() + ") - Empresa: " 
                + empresaProveedor + " | Servicio: " + servicioPrestado;
    }
}
