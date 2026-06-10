package modelo;

public class Usuario extends Persona {
    
    //USAMOS STRINGS PARA FACILITAR CODIGO
    private String username;
    private String password;
    private String rol;         

    public Usuario(String id, String nombre, String apellido, int dni, String username, String password, String rol) {
        super(id, nombre, apellido, dni, "");
        this.username = username;
        this.password = password;
        this.rol      = rol;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public boolean esAdmin() {
        return rol.equals("ADMIN");
    }

    public boolean verificarPassword(String intento) {
        return password.equals(intento);
    }
    
    @Override
    public String getTipo() { return "USUARIO"; }

    @Override
    public String aLinea() {
        return id + "|" + nombre + "|" + apellido + "|" + dni + "|"
             + username + "|" + password + "|" + rol;
    }
    
    //RECONSTRUIR UN USUARIO DESDE UNA LINEA DE TEXTO
    public static Usuario desdeLinea(String linea) {
        String[] p = linea.split("\\|");
        int dni = Integer.parseInt(p[3]);
        return new Usuario(p[0], p[1], p[2], dni, p[4], p[5], p[6]);
        //p[0]=id, p[1]=nombre, p[2]=apellido, p[3]=dni, p[4]=username, p[5]=password, p[6]=rol
    }

    @Override
    public String toString() {
        return "ID: " + id + " | " + getNombreCompleto()
             + " | Usuario: " + username + " | Rol: " + rol;
    }
}
