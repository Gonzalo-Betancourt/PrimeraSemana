import java.util.ArrayList;

public class Barrio {

    private long id;
    private String nombre;
    private String empresaConstructora;

    private ArrayList<Vivienda> viviendas;

    // g y s
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmpresaConstructora() {
        return empresaConstructora;
    }

    public void setEmpresaConstructora(String empresaConstructora) {
        this.empresaConstructora = empresaConstructora;
    }

    public ArrayList<Vivienda> getViviendas() {
        return viviendas;
    }

    public void setViviendas(ArrayList<Vivienda> viviendas) {
        this.viviendas = viviendas;
    }

    // D.1
    public double getSuperficieTotalTerreno(){
        double superficieTotal = 0;
        for (Vivienda v : viviendas){
            superficieTotal += v.getSuperficieTerreno();
        }
        return superficieTotal;
    }

    // D.3
    public double getSuperficieTotalCubierta(){
        double metrosCuadradosTotales = 0;

        for (Vivienda v : viviendas){
            metrosCuadradosTotales += v.getMetrosCuadradosCubiertos();
        }

        return metrosCuadradosTotales;
    }

}
