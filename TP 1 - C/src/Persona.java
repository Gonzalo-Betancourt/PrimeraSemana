import java.util.ArrayList;

public class Persona {

    private String nombre;
    private String tipoDocumentacion;
    private long nroDocumento;
    private int telefono;
    private String email;
    private String celular;

    private ArrayList<Actividad> actividades;
    private Sector sector;

    // g y s
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoDocumentacion() {
        return tipoDocumentacion;
    }

    public void setTipoDocumentacion(String tipoDocumentacion) {
        this.tipoDocumentacion = tipoDocumentacion;
    }

    public long getNroDocumento() {
        return nroDocumento;
    }

    public void setNroDocumento(long nroDocumento) {
        this.nroDocumento = nroDocumento;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public ArrayList<Actividad> getActividades() {
        return actividades;
    }

    public void setActividades(ArrayList<Actividad> actividades) {
        this.actividades = actividades;
    }

    public Sector getSector() {
        return sector;
    }

    public void setSector(Sector sector) {
        this.sector = sector;
    }

    // C.1
    public double totalPuntosAsignados() {
        double totalPuntos = 0;
        for (Actividad a : actividades) {
            totalPuntos += a.getTipoActividad().getPuntosAsignados();
        }
        return totalPuntos;
    }

    // C.2
    public double totalPuntosAsignados (int codigo) {
        double totalPuntos = 0;
        for (Actividad a : actividades) {
            if (a.getTipoActividad().getCodigo() == codigo) totalPuntos += a.getTipoActividad().getPuntosAsignados();
        }
        return totalPuntos;
    }

    // C.3
    public double totalPuntosAsignados (int codigo, int anio) {
        double totalPuntos = 0;
        for (Actividad a : actividades) {
            if (a.getTipoActividad().getCodigo() == codigo && a.getFechaInicio().getYear() == anio)
                totalPuntos += a.getTipoActividad().getPuntosAsignados();
        }
        return totalPuntos;
    }

    // C.4


}
