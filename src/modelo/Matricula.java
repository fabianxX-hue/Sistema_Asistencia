package modelo;

public class Matricula {
    
    //USAMOS STRING PARA FACILITAR CODIGO
    private String id;
    private String idEstudiante;
    private String idCurso;

    public Matricula(String id, String idEstudiante, String idCurso) 
    {
        this.id = id;
        this.idEstudiante = idEstudiante;
        this.idCurso = idCurso;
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
    
    public String aLinea() {
        return id + "|" + idEstudiante + "|" + idCurso;
    }
    
    //RECONSTRUIR LA MATRICULA DESDE UNA LINEA DE TEXTO
    public static Matricula desdeLinea(String linea) {
        String[] p = linea.split("\\|");
        return new Matricula(p[0], p[1], p[2]);
        //p[0]=id, p[1]=idEstudiante, p[2]=idCurso
    }

    @Override
    public String toString() {
        return "MatID: " + id + " | EstID: " + idEstudiante + " | CurID: " + idCurso;
    }
}
