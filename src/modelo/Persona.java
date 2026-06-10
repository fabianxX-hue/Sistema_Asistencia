package modelo;

public abstract class Persona {

    protected String id;
    protected String nombre;
    protected String apellido;
    protected int dni; 
    protected String telefono;  //TELEFONO GUARDADO COMO STRING PARA COMODIDAD

    public Persona(String id, String nombre, String apellido, int dni, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.telefono = telefono;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    } 

    public String getNombreCompleto() {
        return apellido + ", " + nombre;
    }

    public abstract String getTipo();

    public abstract String aLinea();    //METODO PARA CONVERTIR A LINEA DE TEXTO PARA GUARDARLO

    @Override
    public String toString() {
        return "[" + getTipo() + "] " + getNombreCompleto() + " | DNI: " + dni;
    }
}
