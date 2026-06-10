package modelo;

public class Curso {
    
    //USAMOS CASI PURO STRING PARA COMODIDAD
    private String id;
    private String codigo;
    private String nombre;
    private String idDocente;
    private int grado;
    private String seccion;

    public Curso(String id, String codigo, String nombre, String idDocente, int grado, String seccion) 
    {                
        this.id = id;
        this.codigo = codigo;
        this.nombre = nombre;
        this.idDocente = idDocente;
        this.grado = grado;
        this.seccion = seccion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdDocente() {
        return idDocente;
    }

    public void setIdDocente(String idDocente) {
        this.idDocente = idDocente;
    }

    public int getGrado() {
        return grado;
    }

    public void setGrado(int grado) {
        this.grado = grado;
    }

    public String getSeccion() {
        return seccion;
    }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }
    
    public String aLinea() {
        return id + "|" + codigo + "|" + nombre + "|"
             + idDocente + "|" + grado + "|" + seccion;
    }
    
    //RECONSTRUIR EL CURSO DESDE UNA LINEA DE TEXTO
    public static Curso desdeLinea(String linea) {
        String[] p = linea.split("\\|");
        int grado = Integer.parseInt(p[4]);
        return new Curso(p[0], p[1], p[2], p[3], grado, p[5]);
        //p[0]=id, p[1]=codigo, p[2]=nombre, p[3]=idDocente, p[4]=grado, p[5]=seccion
    }

    @Override
    public String toString() {
        return "ID: " + id + " | " + codigo + " - " + nombre
             + " | " + grado + "° " + seccion + " | DocID: " + idDocente;
    }
}
