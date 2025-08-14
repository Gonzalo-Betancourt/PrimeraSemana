import java.util.ArrayList;

public class Vivienda {

    private long id;
    private String calle;
    private int numeroCalle;
    private double superficieTerreno;

    private ArrayList<Habitacion> habitaciones;

    // g y s
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getNumeroCalle() {
        return numeroCalle;
    }

    public void setNumeroCalle(int numeroCalle) {
        this.numeroCalle = numeroCalle;
    }

    public double getSuperficieTerreno() {
        return superficieTerreno;
    }

    public void setSuperficieTerreno(double superficieTerreno) {
        this.superficieTerreno = superficieTerreno;
    }

    public ArrayList<Habitacion> getHabitaciones() {
        return habitaciones;
    }

    public void setHabitaciones(ArrayList<Habitacion> habitaciones) {
        this.habitaciones = habitaciones;
    }

    // D.2
    public double getMetrosCuadradosCubiertos(){
        double metrosCuadrados = 0;
        for (Habitacion h : habitaciones){
            metrosCuadrados += h.getMetrosCuadrados();
        }
        if (metrosCuadrados > superficieTerreno){
            System.out.println("La superficie cubierta no puede ser mayor a la superficie del terreno");
            return 0;
        }
        return metrosCuadrados;
    }

}
