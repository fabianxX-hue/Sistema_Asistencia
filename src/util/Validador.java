package util;

public class Validador {
    
    //VERIFICA QUE EL CAMPO NO ESTE VACIO, NULO, SOLO CON ESPACIOS Y SIN EL CARACTER "|
    public static boolean noEstaVacio(String texto) {
        try {
            return texto != null && !texto.trim().isEmpty() && !texto.contains("|");
        } catch (Exception e) {
            return false;
        }
    }
    
    //VERIFICA QUE SE CUMPLA EL TEXTO OBLIGATORIAMENTE, SIN VACIOS Y SIN EL CARACTER "|"

    public static boolean textoValido(String texto) {
        try {
            return texto != null && !texto.trim().isEmpty() && !texto.contains("|");
        } catch (Exception e) {
            return false;
        }
    }
    
    //VALIDAR QUE SOLO EXISTAN LETRAS Y ESPACIOS (NOMBRES - APELLIDOS)
    public static boolean soloLetras(String texto) {
        try {
            return texto != null && texto.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+");    //VALIDACION DE CARACTERES
        } catch (Exception e) {
            return false;
        }
    }

    //VERIFICA EL DNI Y QUE SEA DE 9 DIGITOS
    public static boolean dniValido(int dni) {
        try {
            return dni >= 00000000 && dni <= 99999999;
        } catch (Exception e) {
            return false;
        }
    }

    //VALDAR QUE EL TELEFONO SEA DE 9 DIGITOS Y QUE COMIENZE EN 9
    public static boolean telefonoValido(String telefono) {
        try {
            if (telefono == null || telefono.trim().isEmpty()) return false;
            return telefono.matches("9\\d{8}"); //REVISION DE TELEFONO
        } catch (Exception e) {
            return false;
        }
    }

    //VALIDAR QUE GRADO SE ENCUENTRE ENTRE 1 Y 6
    public static boolean gradoValido(int grado) {
        try {
            return grado >= 1 && grado <= 6;
        } catch (Exception e) {
            return false;
        }
    }

    //VERIFICA EL MINIMO DE CARACTERES DE LA CONTRASEÑA
    public static boolean passwordValida(String password) {
        try {
            return password != null && password.length() >= 4;
        } catch (Exception e) {
            return false;
        }
    }
    
    //VERIFICA SI UN STRING ES UN ENTERO (ANTES DE PARSEAR)
    public static boolean esEntero(String texto) {
        try {
            if (texto == null || texto.trim().isEmpty()) return false;
            Integer.parseInt(texto.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        } catch (Exception e) {
            return false;
        }
    }
}
