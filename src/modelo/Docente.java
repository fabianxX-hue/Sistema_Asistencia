package modelo;

public class Docente extends Persona {
    
    //USAMOS STRINGS PARA COMODIDAD
    private String codigo;
    private String especialidad;

    public Docente(String id, String nombre, String apellido, int dni, String telefono, String codigo, String especialidad) {              
        super(id, nombre, apellido, dni, telefono);
        this.codigo = codigo;
        this.especialidad = especialidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String getTipo() {
        return "DOCENTE";   
    }

    @Override
    public String aLinea() {
        return id + "|" + nombre + "|" + apellido + "|" + dni + "|"
             + telefono + "|" + codigo + "|" + especialidad;
    }
    
    //RECONSTRUIR UN DOCENTE DESDE UNA LINEA DE TEXTO
    public static Docente desdeLinea(String linea) {
        String[] p = linea.split("\\|");
        int dni = Integer.parseInt(p[3]);
        return new Docente(p[0], p[1], p[2], dni, p[4], p[5], p[6]);
        //p[0]=id, p[1]=nombre, p[2]=apellido, p[3]=dni, p[4]=telefono, p[5]=codigo, p[6]=especialidad
    }

    @Override
    public String toString() {
        return "ID: " + id + " | " + getNombreCompleto()
             + " | DNI: " + dni + " | Código: " + codigo
             + " | Especialidad: " + especialidad;
    }
}
