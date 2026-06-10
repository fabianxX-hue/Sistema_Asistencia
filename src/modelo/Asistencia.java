package modelo;

public class Asistencia {

    //CONSTANTES PARA LOS ESTADOS
    public static final String PRESENTE = "PRESENTE";
    public static final String TARDANZA = "TARDANZA";
    public static final String FALTA    = "FALTA";
    
    //USAMOS PUROS STRINGS POR COMODIDAD EN EL CODIGO
    private String id;
    private String idEstudiante;
    private String idCurso;
    private String fecha;   // FORMATO: YYYY-MM-DD
    private String estado;  
    private String observacion;

    public Asistencia(String id, String idEstudiante, String idCurso, String fecha, String estado, String observacion)
    {                      
        this.id = id;
        this.idEstudiante = idEstudiante;
        this.idCurso = idCurso;
        this.fecha = fecha;
        this.estado = estado;
        this.observacion = observacion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(String idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public String getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(String idCurso) {
        this.idCurso = idCurso;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
    public String aLinea() {
        return id + "|" + idEstudiante + "|" + idCurso + "|"
             + fecha + "|" + estado + "|" + observacion;
    }
    
    //RECONSTRUIR LA ASISTENCIA DESDE UNA LINEA DE TEXTO
    public static Asistencia desdeLinea(String linea) {
        String[] p = linea.split("\\|", 6); // LIMITACION A 6 PARTES POR SI LA OBSERVACION INCLUYE "|"
        String obs = p.length >= 6 ? p[5] : "";
        return new Asistencia(p[0], p[1], p[2], p[3], p[4], obs);
        //p[0]=id, p[1]=idEstudiante, p[2]=idCurso, p[3]=fecha, p[4]=estado, p[5]=observacion
    }

    @Override
    public String toString() {
        return "Fecha: " + fecha + " | EstID: " + idEstudiante
             + " | Estado: " + estado + " | Obs: " + observacion;
    }
}
