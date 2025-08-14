import java.util.ArrayList;
import java.util.List;

public class Expediente {

    private int id;
    private String letra;
    private int numero;
    private String descripcion;
    private String tipo;
    private String ambito;

    private ArrayList<Control> controles;
    private Expediente expedientePadre;
    private ArrayList<Expediente> expedientesHijos;

    // constructores
    public Expediente(int id, String letra, int numero, String descripcion, String tipo, String ambito) {
        this.id = id;
        this.letra = letra;
        this.numero = numero;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.ambito = ambito;
    }

    // getters y setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLetra() {
        return letra;
    }

    public void setLetra(String letra) {
        this.letra = letra;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getAmbito() {
        return ambito;
    }

    public void setAmbito(String ambito) {
        this.ambito = ambito;
    }

    public ArrayList<Control> getControles() {
        return controles;
    }

    public void setControles(ArrayList<Control> controles) {
        this.controles = controles;
    }

    public Expediente getExpedientePadre() {
        return expedientePadre;
    }

    public void setExpedientePadre(Expediente expedientePadre) {
        this.expedientePadre = expedientePadre;
    }

    public ArrayList<Expediente> getExpedientesHijos() {
        return expedientesHijos;
    }

    public void setExpedientesHijos(ArrayList<Expediente> expedientesHijos) {
        this.expedientesHijos = expedientesHijos;
    }

    //

    public void addControles (Control control){
        if (controles == null) controles = new ArrayList<>();
        controles.add(control);
    }

    public void addExpediente (Expediente expediente){
        if (expedientesHijos == null) expedientesHijos = new ArrayList<>();
        expedientesHijos.add(expediente);
        expediente.setExpedientePadre(this);
    }

    // A.1
    public String getCaratulaExpediente(){
        return numero + " - " + letra + " - " + descripcion;
    }

    // A.2
    public String getControlesObligatorios() {
        String controlesObligatorios = "";
        for (Control c : controles){
            if (c.isEsObligatorio()){
                controlesObligatorios += c.getDenominacion();
            }
        }
        return controlesObligatorios;
    }

    // A.3
    public boolean getEstadoControles() {
        boolean controlesObligatoriosAprobados = true;
        for (Control c : controles){
            if (!c.isEsObligatorio() || !c.getEstadoControl().isAprobado()){
                controlesObligatoriosAprobados = false;
                break;
            }
        }
        return controlesObligatoriosAprobados;
    }

    // A.4
    public List<Expediente> listaExpedientes() {
        ArrayList<Expediente> expedientesAsociados = new ArrayList<>();

        agregarExpedientesRecursivo(this, expedientesAsociados);

        return expedientesAsociados;
    }

    private void agregarExpedientesRecursivo(Expediente actual, List<Expediente> expedientesAsociados) {
        expedientesAsociados.add(actual);
        for (Expediente hijo : actual.getExpedientesHijos()) {
            agregarExpedientesRecursivo(hijo, expedientesAsociados);
        }
    }

}
