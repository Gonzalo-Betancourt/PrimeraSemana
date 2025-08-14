import java.util.ArrayList;
import java.util.List;

public class Empleado {

    private String nombre;
    private long cuit;
    private String domicilio;
    private String email;

    private ArrayList<Asistencia> asistencias;
    private ArrayList<Tardanza> tardanzas;
    private RegimenHorario regimenHorario;


    public List<Asistencia> getAsistenciaXMesXAnio(int mes, int anio){
        ArrayList<Asistencia> asistenciasSolicitadas = new ArrayList<>();

        for (Asistencia a : asistencias){
            if (a.getFecha().getYear() == anio && a.getFecha().getMonth() == mes){
                asistenciasSolicitadas.add(a);
            }
        }

        return asistenciasSolicitadas;
    }

    public List<Tardanza> getDiasConTardanza(int mes, int anio){
        ArrayList<Tardanza> diasTardanza = new ArrayList<>();

        for (Asistencia a : asistencias){
            if ((a.getMinuto() - 15 > regimenHorario.getMinutoIngreso() && a.getHora() == regimenHorario.getHoraIngreso()) || a.getHora() > regimenHorario.getHoraIngreso()){
                Tardanza t = new Tardanza();
                t.setTipo(a.getTipo());
                t.setFecha(a.getFecha());
                t.setHora(a.getHora());
                t.setMinuto(a.getMinuto());
                t.setEmpleado(a.getEmpleado()); // si tu modelo lo necesita

                diasTardanza.add(t);
            }
        }

        return diasTardanza;
    }

}
