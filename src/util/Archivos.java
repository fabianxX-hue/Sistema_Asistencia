package util;

import java.io.*;
import java.util.ArrayList;

//CLASE PARA LEER Y EXPORTAR ARCHIVOS
//Los archivos se guardan en .txt y guarda una entidad por linea para cada entidad especifica (Usuario, Curso, Docente, etc)

//UN EJEMPLO
//EST001|Juan|Perez|12345678|987654321|E001|3|A

//PARA GUARDAR LOS ARCHIVOS LOS CONVERTIMOS A STRING CON EL METODO aLinea()
//PARA CARGAR LOS ARCHIVOS LLAMAMOS A desdeLinea() de la clase correspondiente

public class Archivos {

    private static final String CARPETA = "datos/";

    //LEER TODAS LAS LINEAS DE UN ARCHIVO
    public static ArrayList<String> leerLineas(String nombreArchivo)
    {
        ArrayList<String> lineas = new ArrayList<>();
        File archivo = new File(CARPETA + nombreArchivo);   //Funcion para encontrar el archivo

        if (!archivo.exists()) 
        {
            return lineas;
        }

        try {
            BufferedReader lector = new BufferedReader(new FileReader(archivo));
            String linea;
            while ((linea = lector.readLine()) != null) 
            {
                linea = linea.trim();
                if (!linea.isEmpty()) 
                {
                    lineas.add(linea);
                }
            }
            lector.close();
        } catch (IOException e) {
            System.out.println("Error al leer " + nombreArchivo + ": " + e.getMessage());
        }

        return lineas;
    }
    
    //ESCRIBE UNA LISTA DE LINEAS EN UN ARCHIVO (SOBREESCRIBE)
    public static void escribirLineas(String nombreArchivo, ArrayList<String> lineas) {
        
        new File(CARPETA).mkdirs(); //CREA LA CARPETA DATOS SI ESTA NO EXISTE

        try {
            BufferedWriter escritor = new BufferedWriter(new FileWriter(CARPETA + nombreArchivo));
            for (String linea : lineas) 
            {
                escritor.write(linea);
                escritor.newLine();
            }
            escritor.close();
        } catch (IOException e) {
            System.out.println("Error al escribir " + nombreArchivo + ": " + e.getMessage());
        }
    }

    //EXPORTAR REPORTE DE TEXTO A .txt
    public static void exportarReporte(String nombreArchivo, String contenido) {
        
        new File(CARPETA).mkdirs(); //CREA LA CARPETA DATOS SI NO EXISTE
        
        try {
            BufferedWriter escritor = new BufferedWriter(new FileWriter(CARPETA + nombreArchivo));
            escritor.write(contenido);
            escritor.close();
            System.out.println("Reporte exportado a: " + CARPETA + nombreArchivo);
        } catch (IOException e) {
            System.out.println("Error al exportar reporte: " + e.getMessage());
        }
    }
}
