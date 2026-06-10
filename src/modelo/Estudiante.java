package modelo;

public class Estudiante extends Persona {
    
    //USAMOS STRING EN CODIGO Y SECCION PARA MAYOR COMODIDAD
    private String codigo;
    private int grado;   
    private String seccion;

    public Estudiante(String id, String nombre, String apellido, int dni, String telefono, String codigo, int grado, String seccion) {            
        super(id, nombre, apellido, dni, telefono);
        this.codigo = codigo;
        this.grado = grado;
        this.seccion = seccion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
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

    @Override
    public String getTipo() {
        return "ESTUDIANTE"; 
    }

    @Override
    public String aLinea() {
        return id + "|" + nombre + "|" + apellido + "|" + dni + "|"
             + telefono + "|" + codigo + "|" + grado + "|" + seccion;
    }

    //RECONSTRUIR UN ESTUDIANTE DESDE UNA LINEA DE TEXTO
    public static Estudiante desdeLinea(String linea) {
        String[] p = linea.split("\\|");
        int dni   = Integer.parseInt(p[3]);
        int grado = Integer.parseInt(p[6]);
        return new Estudiante(p[0], p[1], p[2], dni, p[4], p[5], grado, p[7]);  
        //p[0]=id, p[1]=nombre, p[2]=apellido, p[3]=dni, p[4]=tel, p[5]=codigo, p[6]=grado, p[7]=seccion
    }

    @Override
    public String toString() {
        return "ID: " + id + " | " + getNombreCompleto()
             + " | DNI: " + dni + " | Código: " + codigo
             + " | " + grado + "° " + seccion;
    }
}
