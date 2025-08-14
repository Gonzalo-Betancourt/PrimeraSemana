import java.util.ArrayList;
import java.util.List;

public class Sector {

    private int numero;
    private String denominacion;
    private String tpo;

    private Sector sectorPadre;
    private ArrayList<Sector> sectoresHijos;
    private ArrayList<Persona> personas;

    // g y s
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getDenominacion() {
        return denominacion;
    }

    public void setDenominacion(String denominacion) {
        this.denominacion = denominacion;
    }

    public String getTpo() {
        return tpo;
    }

    public void setTpo(String tpo) {
        this.tpo = tpo;
    }

    public Sector getSectorPadre() {
        return sectorPadre;
    }

    public void setSectorPadre(Sector sectorPadre) {
        this.sectorPadre = sectorPadre;
    }

    public ArrayList<Sector> getSectoresHijos() {
        return sectoresHijos;
    }

    public void setSectoresHijos(ArrayList<Sector> sectoresHijos) {
        this.sectoresHijos = sectoresHijos;
    }

    public ArrayList<Persona> getPersonas() {
        return personas;
    }

    public void setPersonas(ArrayList<Persona> personas) {
        this.personas = personas;
    }

    // C.4
    public List<Sector> obtenerTotalSubsectores() {

        ArrayList<Sector> subsectores = new ArrayList<>();

        recursionSubsectores(this, subsectores);

        return subsectores;
    }

    public void recursionSubsectores(Sector sector, ArrayList<Sector> subSectores){

        subSectores.add(this);

        for (Sector sectorHijo : sector.getSectoresHijos()){
            recursionSubsectores(sectorHijo,subSectores);
        }

    }


}
